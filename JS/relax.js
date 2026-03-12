const axios = require('axios');
const sendkeys = require('sendkeys-js');

const TOSU_URL = 'http://localhost:24050/json';

async function startRelax() {
    console.log("[C.R] Mode Bar-Bar Aktif! Pake SendKeys.");

    setInterval(async () => {
        try {
            const response = await axios.get(TOSU_URL);
            const data = response.data;

            // State 2 = Gameplay, hitError != 0 = Ada note
            if (data.menu.state === 2 && data.gameplay.hits.hitError !== 0) {
                sendkeys.send('k'); // Ngetap tombol K
                console.log("[HIT] Tap K!");
            }
        } catch (error) {
            // Biarin aja kalo tosu belum konek
        }
    }, 1); // Cek tiap 1ms
}

startRelax();