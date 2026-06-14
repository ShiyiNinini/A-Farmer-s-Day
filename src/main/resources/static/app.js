let state = null;

const terrainLegend = {
    ".": "Soil / plantable",
    "_": "Floor",
    "#": "Wall",
    "x": "Blight / cursed",
    "@": "Farmer",
    "m": "Omen Sheep",
    "y": "Spirit Goat",
    "b": "Golden Beetle",
    "s": "Sellen",
    "k": "Kale",
    "g": "Guts",
    "T": "Bed of Chaos",
    "A": "Teleport",
    "?": "Item"
};

const elements = {
    guide: document.querySelector("#guide-button"),
    guideClose: document.querySelector("#guide-close-button"),
    guideModal: document.querySelector("#guide-modal"),
    save: document.querySelector("#save-button"),
    load: document.querySelector("#load-button"),
    loadClose: document.querySelector("#load-close-button"),
    loadModal: document.querySelector("#load-modal"),
    saveList: document.querySelector("#save-list"),
    restart: document.querySelector("#restart-button"),
    mapName: document.querySelector("#map-name"),
    turn: document.querySelector("#turn"),
    position: document.querySelector("#position"),
    playerStatus: document.querySelector("#player-status"),
    inventory: document.querySelector("#inventory"),
    inventoryCount: document.querySelector("#inventory-count"),
    legend: document.querySelector("#legend"),
    sessionId: document.querySelector("#session-id"),
    mapGrid: document.querySelector("#map-grid"),
    movementPad: document.querySelector("#movement-pad"),
    actions: document.querySelector("#actions"),
    log: document.querySelector("#event-log")
};

const movementPad = [
    {key: "7", label: "NW"},
    {key: "8", label: "N"},
    {key: "9", label: "NE"},
    {key: "4", label: "W"},
    {key: "5", label: "Wait"},
    {key: "6", label: "E"},
    {key: "1", label: "SW"},
    {key: "2", label: "S"},
    {key: "3", label: "SE"}
];

async function api(path, options = {}) {
    const response = await fetch(path, {
        headers: {"Content-Type": "application/json"},
        ...options
    });
    const text = await response.text();
    const payload = text ? JSON.parse(text) : null;
    if (!response.ok) {
        throw new Error(payload?.message || "Request failed.");
    }
    return payload;
}

async function startGame() {
    state = await api("/engine-game", {method: "POST"});
    render();
}

async function sendCommand(key) {
    if (!state || state.gameOver) {
        return;
    }
    state = await api(`/engine-game/${state.sessionId}/commands`, {
        method: "POST",
        body: JSON.stringify({key})
    });
    render();
}

async function saveGame() {
    if (!state) {
        return;
    }
    const name = `${state.mapName} - Turn ${state.turn}`;
    const save = await api(`/engine-game/${state.sessionId}/saves`, {
        method: "POST",
        body: JSON.stringify({name})
    });
    showNotice(`Saved "${save.name}".`);
}

async function openLoadModal() {
    const saves = await api("/engine-game/saves");
    renderSaves(saves);
    elements.loadModal.hidden = false;
    elements.loadClose.focus();
}

function closeLoadModal() {
    elements.loadModal.hidden = true;
    elements.load.focus();
}

function render() {
    elements.mapName.textContent = state.mapName;
    elements.turn.textContent = `Turn ${state.turn}`;
    elements.position.textContent = `(${state.player.x}, ${state.player.y})`;
    renderPlayerStatus();
    elements.sessionId.textContent = `Session ${state.sessionId.slice(0, 8)}`;
    renderInventory();
    renderLegend();
    renderMap();
    renderMovementPad();
    renderActions();
    renderLog();
}

function renderPlayerStatus() {
    elements.playerStatus.innerHTML = "";
    const stats = parsePlayerStats(state.player.description);
    for (const stat of stats) {
        const card = document.createElement("div");
        card.className = "stat-card";

        const label = document.createElement("span");
        label.className = "stat-label";
        label.textContent = stat.label;

        const value = document.createElement("strong");
        value.className = "stat-value";
        value.textContent = stat.value;

        card.append(label, value);
        elements.playerStatus.append(card);
    }
}

function parsePlayerStats(description) {
    const hp = description.match(/HP:\s*([^,]+)/i)?.[1]?.trim() || "-";
    const stamina = description.match(/Stamina:\s*([^,]+)/i)?.[1]?.trim() || "-";
    const runes = description.match(/Current Balance:\s*(\d+)\s*runes/i)?.[1] || "-";
    return [
        {label: "HP", value: hp},
        {label: "Stamina", value: stamina},
        {label: "Runes", value: runes}
    ];
}

function renderInventory() {
    elements.inventory.innerHTML = "";
    const itemCount = state.inventory.length;
    elements.inventoryCount.textContent = `${itemCount} ${itemCount === 1 ? "item" : "items"}`;
    if (state.inventory.length === 0) {
        const empty = document.createElement("div");
        empty.className = "inventory-empty";
        empty.textContent = "Empty";
        elements.inventory.append(empty);
        return;
    }
    for (const entry of groupInventory(state.inventory)) {
        const item = document.createElement("div");
        item.className = "inventory-item";
        const mark = document.createElement("span");
        mark.className = "inventory-mark";
        mark.textContent = entry.name.charAt(0).toUpperCase();

        const name = document.createElement("span");
        name.className = "inventory-name";
        name.textContent = entry.name;

        item.append(mark, name);
        if (entry.count > 1) {
            const count = document.createElement("span");
            count.className = "inventory-count";
            count.textContent = `x${entry.count}`;
            item.append(count);
        }
        elements.inventory.append(item);
    }
}

function groupInventory(inventory) {
    const grouped = new Map();
    for (const item of inventory) {
        grouped.set(item, (grouped.get(item) || 0) + 1);
    }
    return [...grouped.entries()]
        .map(([name, count]) => ({name, count}))
        .sort((left, right) => left.name.localeCompare(right.name));
}

function renderLegend() {
    elements.legend.innerHTML = "";
    for (const [symbol, label] of Object.entries(terrainLegend)) {
        const row = document.createElement("div");
        row.innerHTML = `<span>${symbol}</span><strong>${label}</strong>`;
        elements.legend.append(row);
    }
}

function renderMap() {
    elements.mapGrid.innerHTML = "";
    elements.mapGrid.style.gridTemplateColumns = `repeat(${state.width}, 22px)`;
    for (const cell of state.cells) {
        const tile = document.createElement("button");
        tile.type = "button";
        tile.className = "tile";
        tile.textContent = cell.displayChar;
        tile.title = describeCell(cell);
        if (cell.player) {
            tile.classList.add("player");
        } else if (cell.actor) {
            tile.classList.add("actor");
        } else if (cell.items.length > 0) {
            tile.classList.add("item");
        } else if (cell.ground === "Wall") {
            tile.classList.add("wall");
        } else if (cell.ground === "Soil") {
            tile.classList.add("soil");
        }
        elements.mapGrid.append(tile);
    }
}

function renderActions() {
    elements.actions.innerHTML = "";
    const nonMovementActions = state.actions.filter(action => !isMovementKey(action.key));
    if (nonMovementActions.length === 0) {
        const empty = document.createElement("div");
        empty.className = "empty-actions";
        empty.textContent = "No nearby contextual actions.";
        elements.actions.append(empty);
        return;
    }
    for (const action of nonMovementActions) {
        const button = document.createElement("button");
        button.type = "button";
        button.innerHTML = `<span>${action.key}</span><strong>${cleanDescription(action.description)}</strong>`;
        button.addEventListener("click", () => sendCommand(action.key).catch(showError));
        elements.actions.append(button);
    }
}

function renderMovementPad() {
    elements.movementPad.innerHTML = "";
    for (const control of movementPad) {
        const action = state.actions.find(candidate => candidate.key === control.key);
        const button = document.createElement("button");
        button.type = "button";
        button.className = "pad-key";
        button.disabled = !action;
        button.textContent = control.label;
        if (action) {
            button.title = `${cleanDescription(action.description)} (keyboard ${control.key})`;
            button.addEventListener("click", () => sendCommand(control.key).catch(showError));
        }
        elements.movementPad.append(button);
    }
}

function renderLog() {
    elements.log.innerHTML = "";
    for (const line of [...state.log].reverse().slice(0, 16)) {
        const item = document.createElement("li");
        item.textContent = line;
        elements.log.append(item);
    }
}

function renderSaves(saves) {
    elements.saveList.innerHTML = "";
    if (saves.length === 0) {
        const empty = document.createElement("div");
        empty.className = "empty-actions";
        empty.textContent = "No saves yet.";
        elements.saveList.append(empty);
        return;
    }
    for (const save of saves) {
        const button = document.createElement("button");
        button.type = "button";
        button.className = "save-row";

        const details = document.createElement("span");
        const name = document.createElement("strong");
        name.textContent = save.name;
        const meta = document.createElement("small");
        meta.textContent = `Turn ${save.turn} · ${save.commandCount} commands · ${formatDate(save.updatedAt)}`;
        details.append(name, meta);

        const action = document.createElement("b");
        action.textContent = "Load";

        button.append(details, action);
        button.addEventListener("click", () => loadSave(save.id).catch(showError));
        elements.saveList.append(button);
    }
}

async function loadSave(saveId) {
    state = await api(`/engine-game/saves/${saveId}/load`, {method: "POST"});
    closeLoadModal();
    render();
    showNotice("Save loaded.");
}

function describeCell(cell) {
    const pieces = [`(${cell.x}, ${cell.y})`, cell.ground];
    if (cell.actor) {
        pieces.push(cell.actor);
    }
    if (cell.items.length > 0) {
        pieces.push(`Items: ${cell.items.join(", ")}`);
    }
    return pieces.join(" | ");
}

function showError(error) {
    const item = document.createElement("li");
    item.textContent = error.message;
    item.className = "error";
    elements.log.prepend(item);
}

function showNotice(message) {
    const item = document.createElement("li");
    item.textContent = message;
    elements.log.prepend(item);
}

function formatDate(value) {
    return new Date(value).toLocaleString([], {
        month: "short",
        day: "numeric",
        hour: "2-digit",
        minute: "2-digit"
    });
}

function isMovementKey(key) {
    return ["1", "2", "3", "4", "5", "6", "7", "8", "9"].includes(key);
}

function cleanDescription(description) {
    return description
        .replace(/^Farmer HP:.*?Current Balance: \d+ runes\s*/i, "")
        .replace(/^Farmer\s+/i, "")
        .trim();
}

function openGuide() {
    elements.guideModal.hidden = false;
    elements.guideClose.focus();
}

function closeGuide() {
    elements.guideModal.hidden = true;
    elements.guide.focus();
}

document.addEventListener("keydown", event => {
    if (event.key === "Escape" && !elements.guideModal.hidden) {
        closeGuide();
        return;
    }
    if (event.key === "Escape" && !elements.loadModal.hidden) {
        closeLoadModal();
        return;
    }
    if (!state) {
        return;
    }
    const key = event.key.toLowerCase();
    if (state.actions.some(action => action.key === key)) {
        event.preventDefault();
        sendCommand(key).catch(showError);
    }
});

elements.guide.addEventListener("click", openGuide);
elements.guideClose.addEventListener("click", closeGuide);
elements.guideModal.addEventListener("click", event => {
    if (event.target === elements.guideModal) {
        closeGuide();
    }
});
elements.save.addEventListener("click", () => saveGame().catch(showError));
elements.load.addEventListener("click", () => openLoadModal().catch(showError));
elements.loadClose.addEventListener("click", closeLoadModal);
elements.loadModal.addEventListener("click", event => {
    if (event.target === elements.loadModal) {
        closeLoadModal();
    }
});
elements.restart.addEventListener("click", () => startGame().catch(showError));
startGame().catch(showError);
