package com.oneuibook.checker;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RemoteViews;

import java.time.LocalDate;
import java.util.List;

/** Liquid Glass home-screen widget: this month's fixed spend, checked progress, upcoming pills, and quick actions. */
public final class CheckerWidget extends AppWidgetProvider {
    @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        Store.load(c);
        for (int id : ids) m.updateAppWidget(id, build(c));
    }

    public static final class Mini extends AppWidgetProvider {
        @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
            Store.load(c);
            RemoteViews rv = buildMini(c);
            for (int id : ids) m.updateAppWidget(id, rv);
        }
    }

    public static final class Compact extends AppWidgetProvider {
        @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
            Store.load(c);
            RemoteViews rv = buildCompact(c);
            for (int id : ids) m.updateAppWidget(id, rv);
        }
    }

    static void updateAll(Context c) {
        try {
            AppWidgetManager m = AppWidgetManager.getInstance(c);
            if (m == null) return;
            int[] ids = m.getAppWidgetIds(new ComponentName(c, CheckerWidget.class));
            if (ids != null && ids.length > 0) { RemoteViews v = build(c); for (int id : ids) m.updateAppWidget(id, v); }
            int[] miniIds = m.getAppWidgetIds(new ComponentName(c, Mini.class));
            if (miniIds != null && miniIds.length > 0) { RemoteViews v = buildMini(c); for (int id : miniIds) m.updateAppWidget(id, v); }
            int[] compIds = m.getAppWidgetIds(new ComponentName(c, Compact.class));
            if (compIds != null && compIds.length > 0) { RemoteViews v = buildCompact(c); for (int id : compIds) m.updateAppWidget(id, v); }
        } catch (Throwable ignored) {}
    }

    private static void applyStyle(Context c, RemoteViews v) {
        android.content.SharedPreferences p = Store.prefs(c);
        String style = p.getString("ui_style", p.getString("player_style", "prism"));
        String theme = p.getString("theme", "system");
        boolean isE = "google".equals(style);
        boolean isG = "oneui".equals(style);
        boolean dark;
        if ("dark".equals(theme)) dark = true;
        else if ("light".equals(theme)) dark = false;
        else if (isE) dark = true;
        else dark = (c.getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                == android.content.res.Configuration.UI_MODE_NIGHT_YES;
        int bg = R.drawable.widget_bg;
        if (isE) bg = dark ? R.drawable.widget_bg_android_dark : R.drawable.widget_bg_android_light;
        else if (isG) bg = dark ? R.drawable.widget_bg_oneui_dark : R.drawable.widget_bg_oneui_light;
        v.setInt(R.id.w_root, "setBackgroundResource", bg);
        int fg = ((isE || isG) && !dark) ? 0xFF14161A : 0xFFFFFFFF;
        int fg2 = ((isE || isG) && !dark) ? 0xFF5A6070 : 0xCCF0F4FA;
        v.setTextColor(R.id.w_total, fg);
        v.setTextColor(R.id.w_sub, fg2);
    }

    static RemoteViews buildMini(Context c) {
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_checker_mini);
        applyStyle(c, v);
        LocalDate t = Store.today();
        double month = Store.monthCharges(t.getYear(), t.getMonthValue(), false);
        List<Store.Due> next = Store.dues(t, t.plusDays(60));
        Store.Due first = null;
        for (Store.Due d : next) if (!d.paid()) { first = d; break; }
        v.setTextViewText(R.id.w_total, Store.won(month));
        v.setTextViewText(R.id.w_sub, first != null ? (Store.relDay(first.date) + " · " + first.sub.name) : c.getString(R.string.w_empty));
        Intent open = new Intent(c, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        v.setOnClickPendingIntent(R.id.w_root, PendingIntent.getActivity(c, 501, open, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT));
        Intent add = new Intent(c, MainActivity.class).putExtra("open_add", true).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        v.setOnClickPendingIntent(R.id.w_add, PendingIntent.getActivity(c, 502, add, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT));
        return v;
    }

    static RemoteViews buildCompact(Context c) {
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_checker_compact);
        applyStyle(c, v);
        LocalDate t = Store.today();
        double month = Store.monthCharges(t.getYear(), t.getMonthValue(), false);
        double paid = Store.monthCharges(t.getYear(), t.getMonthValue(), true);
        v.setTextViewText(R.id.w_total, Store.won(month));
        v.setTextViewText(R.id.w_sub, c.getString(R.string.w_checked, Store.won(paid)));
        v.setProgressBar(R.id.w_progress, 1000, month <= 0 ? 0 : (int) Math.round(paid / month * 1000), false);
        Intent open = new Intent(c, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        v.setOnClickPendingIntent(R.id.w_root, PendingIntent.getActivity(c, 503, open, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT));
        return v;
    }

    static String line(Store.Due d) {
        return d.sub.name + " · " + Store.amount(d.sub);
    }

    static RemoteViews build(Context c) {
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_checker);
        applyStyle(c, v);
        LocalDate t = Store.today();
        double month = Store.monthCharges(t.getYear(), t.getMonthValue(), false);
        double paid = Store.monthCharges(t.getYear(), t.getMonthValue(), true);
        v.setTextViewText(R.id.w_total, Store.won(month));
        v.setTextViewText(R.id.w_sub, c.getString(R.string.w_checked, Store.won(paid)));
        v.setProgressBar(R.id.w_progress, 1000, month <= 0 ? 0 : (int) Math.round(paid / month * 1000), false);

        List<Store.Due> next = Store.dues(t, t.plusDays(60));
        Store.Due first = null, second = null;
        for (Store.Due d : next) {
            if (d.paid()) continue;
            if (first == null) first = d;
            else { second = d; break; }
        }

        if (first == null) {
            v.setViewVisibility(R.id.w_row1, View.VISIBLE);
            v.setTextViewText(R.id.w_next1, c.getString(R.string.w_empty));
            v.setViewVisibility(R.id.w_due1, View.GONE);
            v.setViewVisibility(R.id.w_row2, View.GONE);
        } else {
            v.setViewVisibility(R.id.w_row1, View.VISIBLE);
            v.setTextViewText(R.id.w_next1, line(first));
            v.setViewVisibility(R.id.w_due1, View.VISIBLE);
            v.setTextViewText(R.id.w_due1, Store.relDay(first.date));
            Intent row1Intent = new Intent(c, MainActivity.class)
                    .putExtra("sub_id", first.sub.id)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            v.setOnClickPendingIntent(R.id.w_row1, PendingIntent.getActivity(
                    c, 11, row1Intent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT));

            if (second != null) {
                v.setViewVisibility(R.id.w_row2, View.VISIBLE);
                v.setTextViewText(R.id.w_next2, line(second));
                v.setViewVisibility(R.id.w_due2, View.VISIBLE);
                v.setTextViewText(R.id.w_due2, Store.relDay(second.date));
                Intent row2Intent = new Intent(c, MainActivity.class)
                        .putExtra("sub_id", second.sub.id)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                v.setOnClickPendingIntent(R.id.w_row2, PendingIntent.getActivity(
                        c, 12, row2Intent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT));
            } else {
                v.setViewVisibility(R.id.w_row2, View.GONE);
            }
        }

        Intent open = new Intent(c, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        v.setOnClickPendingIntent(R.id.w_root, PendingIntent.getActivity(c, 7, open, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT));

        Intent add = new Intent(c, MainActivity.class)
                .putExtra("open_add", true)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        v.setOnClickPendingIntent(R.id.w_add, PendingIntent.getActivity(c, 8, add, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT));
        return v;
    }
}
