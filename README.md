Sistem Multi-Agent pentru Audit și Diagnostic Tehnic (JADE + Pydantic AI)
Echipa: Vavrici Ioana Veronica & Miron Evelina

Curs: Sisteme Inteligente

 Descrierea Proiectului
Acest sistem utilizează o arhitectură hibridă pentru a oferi consultanță tehnică inteligentă. Agenții JADE gestionează interfața și fluxul de comunicare, în timp ce un agent executor în Python (Pydantic AI) procesează cererile folosind modelul Qwen 2.5 prin Ollama.

 Instalare și Configurare
1. Componenta AI (Python & Ollama)
Instalați Ollama și descărcați modelul: ollama run qwen2.5:1.5b.

Instalați bibliotecile necesare:

Bash

pip install fastapi uvicorn pydantic-ai
2. Componenta Java (JADE)
Importați proiectul în Eclipse.

Asigurați-vă că fișierul jade.jar este adăugat în Build Path.

 Lansarea în Execuție (Ordinea corectă)
Pasul 1: Pornirea Serverului Python
Deschideți un terminal în folderul python_service/src și rulați:

PowerShell

$env:USE_OLLAMA="1"
py -m uvicorn app:app --reload --port 8000
Așteptați mesajul: INFO: Application startup complete.

Pasul 2: Pornirea Agenților JADE din Eclipse
Click dreapta pe proiect -> Run As -> Run Configurations.

Main Class: jade.Boot.

Program Arguments:

Plaintext

-gui -agents manager:agents.ManagerAgent;expert:agents.ExpertAgent;auditor:agents.AuditorAgent
Apăsați Run.

Utilizarea Aplicației
În fereastra Audit Manager Console, introduceți o cerere (ex: 30 celsius to Fahrenheit).

Apăsați Ask Expert pentru a primi diagnosticul de la AI.

Verificați Sniffer Agent pentru a vedea fluxul de mesaje FIPA-Request.

Folosiți butonul Shut Down System pentru închiderea coordonată a agenților.
