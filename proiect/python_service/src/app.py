import os
from fastapi import FastAPI
from pydantic import BaseModel
from pydantic_ai import Agent
from pydantic_ai.models.openai import OpenAIChatModel
from pydantic_ai.providers.ollama import OllamaProvider

# Configurare Model
MODEL = OpenAIChatModel(
    model_name="qwen2.5:1.5b-instruct",
    provider=OllamaProvider(base_url="http://localhost:11434/v1"),
)

# Agentul returnează acum direct String, nu o clasă complexă
agent = Agent(
    MODEL,
    system_prompt="You are a technical support expert. Use tools to analyze data. Always reply in English.",
)

@agent.tool_plain
def celsius_to_fahrenheit(celsius: float) -> str:
    """Converts Celsius to Fahrenheit."""
    f = (celsius * 9/5) + 32
    return f"{celsius}C is {f:.2f}F."

app = FastAPI()

class SolveRequest(BaseModel):
    instruction: str

@app.post("/agent/solve")
async def solve(req: SolveRequest):
    try:
       
        result = await agent.run(req.instruction)
        
       
        if hasattr(result, 'data'):
            return str(result.data)
        else:
           
            return str(result)
            
    except Exception as e:
        print(f"DEBUG Python Error: {e}")
        return f"Python Error: {str(e)}"