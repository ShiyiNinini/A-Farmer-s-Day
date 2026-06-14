const merchantStock = {
    Kale: ["Broadsword", "Dragonslayer Greatsword", "Watering Can"],
    Sellen: ["Broadsword", "Dragonslayer Greatsword", "Katana", "Axe"]
};

const cropLabels = {
    APPLE: "Apple Tree",
    BANANA: "Banana Tree",
    PEAR: "Pear Tree"
};

let gameState = null;
let selectedPlot = null;

const elements = {
    newGame: document.querySelector("#new-game-button"),
    turn: document.querySelector("#turn"),
    runes: document.querySelector("#runes"),
    hp: document.querySelector("#hp"),
    stamina: document.querySelector("#stamina"),
    inventory: document.querySelector("#inventory"),
    favorability: document.querySelector("#favorability"),
    farmGrid: document.querySelector("#farm-grid"),
    gameId: document.querySelector("#game-id"),
    selectedPlot: document.querySelector("#selected-plot"),
    cropSelect: document.querySelector("#crop-select"),
    plant: document.querySelector("#plant-button"),
    water: document.querySelector("#water-button"),
    harvest: document.querySelector("#harvest-button"),
    turnButton: document.querySelector("#turn-button"),
    merchantSelect: document.querySelector("#merchant-select"),
    purchaseItemSelect: document.querySelector("#purchase-item-select"),
    purchase: document.querySelector("#purchase-button"),
    npcSelect: document.querySelector("#npc-select"),
    giftSelect: document.querySelector("#gift-select"),
    gift: document.querySelector("#gift-button"),
    log: document.querySelector("#event-log")
};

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

async function createGame() {
    gameState = await api("/games", {method: "POST"});
    selectedPlot = gameState.farmPlots[0];
    addLog("New game created.");
    render();
}

async function runAction(path, body) {
    if (!gameState) {
        addLog("Create a game first.", true);
        return;
    }
    try {
        const result = await api(`/games/${gameState.gameId}${path}`, {
            method: "POST",
            body: body ? JSON.stringify(body) : undefined
        });
        gameState = result.state;
        selectedPlot = findSelectedPlot();
        addLog(result.message);
        render();
    } catch (error) {
        addLog(error.message, true);
    }
}

function findSelectedPlot() {
    if (!selectedPlot || !gameState) {
        return gameState?.farmPlots[0] || null;
    }
    return gameState.farmPlots.find(plot => plot.x === selectedPlot.x && plot.y === selectedPlot.y) || gameState.farmPlots[0];
}

function addLog(message, isError = false) {
    const item = document.createElement("li");
    item.textContent = message;
    if (isError) {
        item.classList.add("error");
    }
    elements.log.prepend(item);
    while (elements.log.children.length > 8) {
        elements.log.lastChild.remove();
    }
}

function render() {
    if (!gameState) {
        return;
    }
    elements.turn.textContent = gameState.turn;
    elements.runes.textContent = gameState.runes;
    elements.hp.textContent = `${gameState.hitPoints}/${gameState.maxHitPoints}`;
    elements.stamina.textContent = `${gameState.stamina}/${gameState.maxStamina}`;
    elements.gameId.textContent = `Save ${gameState.gameId.slice(0, 8)}`;
    renderMap(gameState.inventory, elements.inventory);
    renderMap(gameState.npcFavorability, elements.favorability);
    renderFarm();
    renderGiftOptions();
    updateButtons();
}

function renderMap(map, target) {
    target.innerHTML = "";
    const entries = Object.entries(map);
    if (entries.length === 0) {
        const empty = document.createElement("li");
        empty.textContent = "Empty";
        target.append(empty);
        return;
    }
    for (const [name, value] of entries) {
        const item = document.createElement("li");
        item.innerHTML = `<span>${name}</span><strong>${value}</strong>`;
        target.append(item);
    }
}

function renderFarm() {
    elements.farmGrid.innerHTML = "";
    for (const plot of gameState.farmPlots) {
        const button = document.createElement("button");
        button.type = "button";
        button.className = "plot";
        if (plot.crop) {
            button.classList.add("has-crop");
        }
        if (selectedPlot && selectedPlot.x === plot.x && selectedPlot.y === plot.y) {
            button.classList.add("selected");
        }
        const title = plot.crop ? cropLabels[plot.crop] : "Soil";
        const progress = plot.crop
            ? plot.fruitReady ? "fruit ready" : `${plot.waterCount} waterings`
            : "empty";
        button.innerHTML = `<strong>${title}</strong><span>(${plot.x}, ${plot.y}) - ${progress}</span>`;
        button.addEventListener("click", () => {
            selectedPlot = plot;
            render();
        });
        elements.farmGrid.append(button);
    }
    elements.selectedPlot.textContent = selectedPlot ? `(${selectedPlot.x}, ${selectedPlot.y})` : "none";
}

function renderGiftOptions() {
    elements.giftSelect.innerHTML = "";
    const giftable = ["Omen Sheep Egg", "Broadsword", "Dragonslayer Greatsword", "Golden Egg", "Katana"]
        .filter(item => gameState.inventory[item] > 0);
    for (const itemName of giftable) {
        const option = document.createElement("option");
        option.value = itemName;
        option.textContent = itemName;
        elements.giftSelect.append(option);
    }
}

function updatePurchaseOptions() {
    elements.purchaseItemSelect.innerHTML = "";
    for (const itemName of merchantStock[elements.merchantSelect.value]) {
        const option = document.createElement("option");
        option.value = itemName;
        option.textContent = itemName;
        elements.purchaseItemSelect.append(option);
    }
}

function updateButtons() {
    const hasGame = Boolean(gameState);
    const hasPlot = Boolean(selectedPlot);
    elements.plant.disabled = !hasGame || !hasPlot;
    elements.water.disabled = !hasGame || !hasPlot;
    elements.harvest.disabled = !hasGame || !hasPlot;
    elements.turnButton.disabled = !hasGame;
    elements.purchase.disabled = !hasGame;
    elements.gift.disabled = !hasGame || elements.giftSelect.options.length === 0;
}

elements.newGame.addEventListener("click", () => createGame().catch(error => addLog(error.message, true)));
elements.merchantSelect.addEventListener("change", updatePurchaseOptions);
elements.plant.addEventListener("click", () => runAction("/actions/plant", {
    cropType: elements.cropSelect.value,
    x: selectedPlot.x,
    y: selectedPlot.y
}));
elements.water.addEventListener("click", () => runAction("/actions/water", {x: selectedPlot.x, y: selectedPlot.y}));
elements.harvest.addEventListener("click", () => runAction("/actions/harvest", {x: selectedPlot.x, y: selectedPlot.y}));
elements.turnButton.addEventListener("click", () => runAction("/turns"));
elements.purchase.addEventListener("click", () => runAction("/actions/purchase", {
    merchant: elements.merchantSelect.value,
    itemName: elements.purchaseItemSelect.value
}));
elements.gift.addEventListener("click", () => runAction("/actions/gift", {
    npc: elements.npcSelect.value,
    itemName: elements.giftSelect.value
}));

updatePurchaseOptions();
createGame().catch(error => addLog(error.message, true));
