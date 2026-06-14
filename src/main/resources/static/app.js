let state = null;

const terrainLegend = {
    ".": "Blight / open ground",
    "_": "Floor",
    "#": "Wall",
    "x": "Soil",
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
    restart: document.querySelector("#restart-button"),
    mapName: document.querySelector("#map-name"),
    turn: document.querySelector("#turn"),
    position: document.querySelector("#position"),
    playerStatus: document.querySelector("#player-status"),
    inventory: document.querySelector("#inventory"),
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

function render() {
    elements.mapName.textContent = state.mapName;
    elements.turn.textContent = `Turn ${state.turn}`;
    elements.position.textContent = `(${state.player.x}, ${state.player.y})`;
    elements.playerStatus.textContent = state.player.description;
    elements.sessionId.textContent = `Session ${state.sessionId.slice(0, 8)}`;
    renderInventory();
    renderLegend();
    renderMap();
    renderMovementPad();
    renderActions();
    renderLog();
}

function renderInventory() {
    elements.inventory.innerHTML = "";
    if (state.inventory.length === 0) {
        const item = document.createElement("li");
        item.textContent = "Inventory is empty";
        elements.inventory.append(item);
        return;
    }
    for (const entry of state.inventory) {
        const item = document.createElement("li");
        item.textContent = entry;
        elements.inventory.append(item);
    }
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
        button.innerHTML = `<strong>${control.key}</strong><span>${control.label}</span>`;
        if (action) {
            button.title = cleanDescription(action.description);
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

function isMovementKey(key) {
    return ["1", "2", "3", "4", "5", "6", "7", "8", "9"].includes(key);
}

function cleanDescription(description) {
    return description
        .replace(/^Farmer HP:.*?Current Balance: \d+ runes\s*/i, "")
        .replace(/^Farmer\s+/i, "")
        .trim();
}

document.addEventListener("keydown", event => {
    if (!state) {
        return;
    }
    const key = event.key.toLowerCase();
    if (state.actions.some(action => action.key === key)) {
        event.preventDefault();
        sendCommand(key).catch(showError);
    }
});

elements.restart.addEventListener("click", () => startGame().catch(showError));
startGame().catch(showError);
