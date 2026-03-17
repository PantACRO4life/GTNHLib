package com.gtnewhorizon.gtnhlib.util.numberformatting;

import java.util.Locale;

import com.gtnewhorizon.gtnhlib.config.Config;

@Config(modid = "gtnhlib", category = "number_formatting", filename = "gtnhlib-number-formatting")
public final class NumberFormatConfig {

    /**
     * Number display format. Uses Unicode CLDR–based locale rules for decimal separator, grouping separator, and
     * grouping size (e.g. lakh/crore in India).
     * <ul>
     * <li><b>NONE</b> – Unformatted (e.g. 1234567.89)</li>
     * <li><b>SYSTEM</b> – Use the JVM default format locale</li>
     * <li><b>en_US</b> – US English: 1,234,567.89</li>
     * <li><b>de_DE</b> – German (Germany): 1.234.567,89</li>
     * <li><b>en_IN</b> – English (India, lakh/crore): 12,34,567.89</li>
     * <li><b>fr_FR</b> – French (France): 1 234 567,89</li>
     * </ul>
     */
    @Config.Comment({
            "Number format mode: NONE (raw), SYSTEM (JVM default), or locale code: en_US, de_DE, en_IN, fr_FR" })
    @Config.DefaultString("SYSTEM")
    public static String localePreference = "SYSTEM";

    @Config.Comment({ "Completely disables ALL number formatting, all numbers will show 'raw', i.e. 1000000",
            "Overridden by localePreference = NONE. Kept for backward compatibility." })
    @Config.DefaultBoolean(false)
    public static boolean disableFormattedNotation = false;

    @Config.Comment({
            "Completely disables exponential notation. No scientific, standard form or engineering notation." })
    @Config.DefaultBoolean(false)
    public static boolean globalDisableExponentialNotation = false;

    @Config.Comment({ "True indicates to use mB, false uses GregTech L." })
    @Config.DefaultBoolean(true)
    public static boolean useForgeFluidMillibuckets = true;

    @Config.Comment({ "Controls how very large numbers are rendered when scientific notation is used.",
            "  SCIENTIFIC   – Standard scientific notation (e.g. 1.23e12)",
            "  ENGINEERING  – Engineering notation with exponent in multiples of 3 (e.g. 123e9)",
            "  POWER_OF_TEN – Power-of-ten notation using explicit multiplication (e.g. 1.23*10^12)",
            "Invalid values will cause the game to fail fast with an error." })
    @Config.DefaultString("SCIENTIFIC")
    public static String formatPattern = "SCIENTIFIC";

    @Config.Ignore
    public static ExponentialFormat EXPONENTIAL_FORMAT = ExponentialFormat.SCIENTIFIC;

    /**
     * Returns the locale to use for number formatting, or null if formatting is disabled (NONE). SYSTEM uses the JVM
     * default format locale; other values use the corresponding CLDR locale.
     */
    public static Locale getFormatLocale() {
        if (localePreference == null) return Locale.getDefault(Locale.Category.FORMAT);
        String p = localePreference.trim();
        if (p.isEmpty() || "NONE".equalsIgnoreCase(p)) return null;
        if ("SYSTEM".equalsIgnoreCase(p)) return Locale.getDefault(Locale.Category.FORMAT);
        Locale l = Locale.forLanguageTag(p.replace('_', '-'));
        if (l.getLanguage().isEmpty()) return Locale.getDefault(Locale.Category.FORMAT);
        return l;
    }
}
