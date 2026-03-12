import pydirectinput
import time
import random
import threading
import tkinter as tk
import keyboard

# ================= CONFIGURASI =================
TARGET_ACCURACY = 98.5
PANIC_KEY = 'f8'
START_KEY = 'enter' # Tekan Enter saat map mulai untuk sinkronisasi
KEY_1 = 't' 
KEY_2 = 'y'
# Simulasikan data map (delay antar hit dalam ms)
# Di versi pro, ini diisi hasil parsing file .osu
MAP_DATA = [500, 1000, 1500, 2000, 2500, 3000] 
# ===============================================

class AemeathRelax:
    def __init__(self):
        self.active = True
        self.key_alt = False
        
        # Overlay UI (Punya kamu udah cantik, aku pertahanin!)
        self.root = tk.Tk()
        self.root.overrideredirect(True)
        self.root.geometry("+20+20") 
        self.root.wm_attributes("-topmost", True)
        self.root.config(bg="black")
        
        self.status_label = tk.Label(self.root, text="AEMEATH RELAX: READY", 
                                     font=("Segoe UI", 11, "bold"), fg="#EC13B6", bg="black")
        self.status_label.pack()

    def panic_checker(self):
        while self.active:
            if keyboard.is_pressed(PANIC_KEY):
                self.active = False
                self.status_label.config(text="RELAX: TERMINATED", fg="red")
                print("\n[!] Emergency Stop Activated!")
                break
            time.sleep(0.01)

    def relax_logic(self):
        print(f"[*] Menunggu tombol '{START_KEY}' untuk sinkronisasi...")
        keyboard.wait(START_KEY)
        
        self.status_label.config(text="AEMEATH RELAX: ACTIVE", fg="#00FF00")
        
        # LOGIKA ABSOLUTE TIME (Mirip Video Crin)
        start_time = time.time() * 1000 
        
        for offset in MAP_DATA:
            if not self.active: break
            
            target_time = start_time + offset
            
            # High-Precision Waiting (Bukan sleep biasa)
            while (time.time() * 1000) < target_time:
                if not self.active: break
                pass 
            
            # Humanization: Kasih sedikit variasi biar gak kedetect bot kaku
            if random.uniform(0, 100) > TARGET_ACCURACY:
                time.sleep(random.uniform(0.005, 0.01))

            # Pelatuk Input
            current_key = KEY_1 if not self.key_alt else KEY_2
            pydirectinput.press(current_key)
            self.key_alt = not self.key_alt
            
            print(f"[HIT] Tapped {current_key} at {offset}ms")

    def run(self):
        threading.Thread(target=self.panic_checker, daemon=True).start()
        threading.Thread(target=self.relax_logic, daemon=True).start()
        self.root.mainloop()

if __name__ == "__main__":
    try:
        bot = AemeathRelax()
        bot.run()
    except KeyboardInterrupt:
        print("\n[!] Program ditutup dengan aman oleh User.")
    except Exception as e:
        print(f"\n[!] Ada masalah lain: {e}")