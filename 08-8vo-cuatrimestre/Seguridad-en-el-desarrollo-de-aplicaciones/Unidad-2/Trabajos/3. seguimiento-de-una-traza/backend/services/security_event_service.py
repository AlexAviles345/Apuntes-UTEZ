from loguru import logger


def normalize_event_payload(payload):
    return {
        "username": payload["username"].strip().lower(),
        "ip": payload["ip"].strip(),
        "attempts": int(payload.get("attempts", 0)),
    }


def build_lockout_policy(event):
    attempts = event["attempts"]
    retry_after_seconds = 0
    if (attempts >= 3): 
        retry_after_seconds = 60 * (attempts - 2)
    must_lock = attempts >= 3

    return {
        "must_lock": must_lock,
        "retry_after_seconds": retry_after_seconds,
    }


def process_security_event(payload):
    event = normalize_event_payload(payload)
    logger.debug(
        "Event normalized username={} ip={} attempts={}",
        event["username"],
        event["ip"],
        event["attempts"],
    )

    policy = build_lockout_policy(event)

    return {
        "event": event,
        "policy": policy,
    }
