package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * German text for the keyboard's own drawers (clipboard, emoji, GIF), keyed by the English
 * string the drawer code already carries. Anything missing falls back to the English text.
 */
final class GermanUi {
    private GermanUi() {}

    private static final Map<String, String> TEXT = new HashMap<>();
    static {
        TEXT.put("Screenshot copied — paste it here", "Screenshot kopiert — füge ihn hier ein");
        TEXT.put("Delete", "Löschen");
        TEXT.put("Screenshot", "Screenshot");
        TEXT.put("Incognito mode is on\nClipboard is hidden and nothing new is being saved",
                "Incognito-Modus ist aktiv\nDie Zwischenablage ist verborgen und es wird nichts Neues gespeichert");
        TEXT.put("Nothing copied yet", "Noch nichts kopiert");
        TEXT.put("Unpin", "Abheften aufheben");
        TEXT.put("Pin", "Anheften");
        TEXT.put("Expand", "Ausklappen");
        TEXT.put("Collapse", "Einklappen");
        TEXT.put("Powered by KLIPY", "Bereitgestellt von KLIPY");
        TEXT.put("Search KLIPY...", "KLIPY durchsuchen...");
        TEXT.put("Undo", "Rückgängig");
        TEXT.put("No recent emojis yet", "Noch keine kürzlich genutzten Emojis");
        TEXT.put("  •  Long-press any emoji to delete it", "  •  Halte einen Emoji gedrückt, um ihn zu löschen");
        TEXT.put("  •  Long-press any GIF to delete it", "  •  Halte einen GIF gedrückt, um ihn zu löschen");
        TEXT.put("Loading...", "Wird geladen...");
        TEXT.put("Couldn't load: ", "Konnte nicht geladen werden: ");
        TEXT.put("No results", "Keine Ergebnisse");
        TEXT.put("Recently used", "Kürzlich verwendet");
        TEXT.put("Search results", "Suchergebnisse");
        TEXT.put("Trending now", "Gerade im Trend");
        TEXT.put("This app doesn't allow sending GIFs here", "Diese App erlaubt hier kein Senden von GIFs");
        TEXT.put("This app doesn't allow sending screenshots here", "Diese App erlaubt hier kein Senden von Screenshots");
        TEXT.put("Couldn't load GIF", "GIF konnte nicht geladen werden");
        TEXT.put("Microphone permission is needed", "Die Mikrofon-Berechtigung wird benötigt");
        TEXT.put("No internet connection for voice typing", "Keine Internetverbindung für die Diktierfunktion");
        TEXT.put("Voice typing failed", "Diktierfunktion fehlgeschlagen");
        TEXT.put("Voice typing isn't available on this device", "Die Diktierfunktion ist auf diesem Gerät nicht verfügbar");
        TEXT.put("GIF copied — paste it here", "GIF kopiert — füge ihn hier ein");
    }

    /** German for the given English drawer text, or the English text itself if not translated yet. */
    static String get(String english) {
        String de = TEXT.get(english);
        return de != null ? de : english;
    }

    static final String[] EMOJI_CATEGORIES = {
        "Kürzlich verwendet",
        "Gesichter & Emotionen",
        "Personen & Körper",
        "Natur, Veranstaltungen & Islam",
        "Tiere",
        "Essen & Trinken",
        "Reisen & Orte",
        "Symbole & Flaggen"
    };
}
