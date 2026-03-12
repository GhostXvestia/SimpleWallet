#include <windows.h>
#include <tlhelp32.h>
#include <iostream>

// Biar gak error pas cari proses
DWORD GetProcId(const char* procName) {
    DWORD procId = 0;
    HANDLE hSnap = CreateToolhelp32Snapshot(TH32CS_SNAPPROCESS, 0);
    if (hSnap != INVALID_HANDLE_VALUE) {
        PROCESSENTRY32 procEntry;
        procEntry.dwSize = sizeof(procEntry);
        if (Process32First(hSnap, &procEntry)) {
            do {
                if (stricmp(procEntry.szExeFile, procName) == 0) {
                    procId = procEntry.th32ProcessID;
                    break;
                }
            } while (Process32Next(hSnap, &procEntry));
        }
    }
    CloseHandle(hSnap);
    return procId;
}

int main() {
    // Pastikan nama file DLL ini sama dengan yang kamu buat nanti!
    const char* dllPath = "freedom_cheat.dll"; 
    const char* procName = "osu!.exe";

    std::cout << "Menunggu osu!.exe kebuka..." << std::endl;
    
    DWORD procId = 0;
    while (!procId) {
        procId = GetProcId(procName);
        Sleep(100);
    }

    std::cout << "Ketemu! PID: " << procId << ". Lagi aku suntik (inject) ya..." << std::endl;

    HANDLE hProc = OpenProcess(PROCESS_ALL_ACCESS, FALSE, procId);
    if (hProc) {
        void* loc = VirtualAllocEx(hProc, 0, MAX_PATH, MEM_COMMIT | MEM_RESERVE, PAGE_READWRITE);
        WriteProcessMemory(hProc, loc, dllPath, strlen(dllPath) + 1, 0);
        CreateRemoteThread(hProc, 0, 0, (LPTHREAD_START_ROUTINE)LoadLibraryA, loc, 0, 0);
        CloseHandle(hProc);
        std::cout << "Selesai! Coba cek gamenya! <3" << std::endl;
    }

    return 0;
}