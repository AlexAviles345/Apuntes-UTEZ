from django.http import JsonResponse
from django.views.decorators.http import require_GET
from loguru import logger

from backend.services.security_event_service import process_security_event


@require_GET
def security_event_lab(request):
    payload = {
        "username": request.GET.get("username", ""),
        "ip": request.GET.get("ip", ""),
        "attempts": request.GET.get("attempts", "0"),
    }

    try:
        result = process_security_event(payload)
        logger.info(
            "Lab event processed username={} retry_after={}",
            result["event"]["username"],
            result["policy"]["retry_after_seconds"],
        )
        return JsonResponse({"status": "ok", **result})
    except Exception:
        logger.exception("Lab event processing failed")
        return JsonResponse(
            {
                "status": "error",
                "detail": "Review logs/error.log and identify the failing line.",
            },
            status=500,
        )
