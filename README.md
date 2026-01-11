Sistem Multi-Agent (SMA) pentru Audit și Diagnostic Tehnic
Descrierea Problemei
Acest proiect implementează un sistem hibrid pentru monitorizarea și auditarea componentelor hardware/software. Problema abordată este necesitatea unui asistent inteligent care să poată interpreta date tehnice brute și să ofere soluții de diagnostic folosind un model de limbaj (LLM).

Sistemul utilizează agenți JADE pentru coordonare și comunicare, integrați cu un agent executor în Python bazat pe Pydantic AI.

Tehnologii Utilizate
Java 1.8 & JADE: Managementul agenților și protocolul FIPA-Request.

Python 3.10+ & FastAPI: Backend-ul pentru serviciile AI.

Pydantic AI & Ollama: Integrarea modelului Qwen 2.5 pentru procesarea limbajului natural.

Instalare și Configurare
1. Prerechizite
Instalați Ollama și descărcați modelul: ollama run qwen2.5:1.5b.

Asigurați-vă că aveți JADE (bibliotecile .jar) configurate în Eclipse.

2. Configurare Python
Navigați în folderul python_service și instalați dependențele:

Bash

pip install fastapi uvicorn pydantic-ai
Lansare în Execuție
Pasul 1: Pornirea Backend-ului AI
Deschideți un terminal în /python_service/src și rulați:

PowerShell

$env:USE_OLLAMA="1"
py -m uvicorn app:app --reload --port 8000
Verificați dacă apare mesajul: Application startup complete.

Pasul 2: Pornirea Platformei JADE
Lansați Eclipse și porniți configurația JADE.

Agenții manager, expert și auditor se vor porni automat.

Verificați consola pentru mesajul: ExpertAgent s-a inregistrat in DF.

Pasul 3: Utilizarea Aplicației
În fereastra Audit Manager Console, introduceți o cerere (ex: "30 celsius to Fahrenheit").

Apăsați butonul Ask Expert și așteptați răspunsul diagnostic.

Pentru oprirea sistemului, folosiți butonul Shut Down System.
