from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI(title="AI Expense Python Backend")


@app.get("/health")
def health():
    return {"status": "ok"}


class ReceiptUpload(BaseModel):
    filename: str | None = None
    data: dict | None = None


@app.post("/api/v1/upload/receipt")
def upload_receipt(payload: ReceiptUpload):
    return {
        "status": "received",
        "filename": payload.filename
    }