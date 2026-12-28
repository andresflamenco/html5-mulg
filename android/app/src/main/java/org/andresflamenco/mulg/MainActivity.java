
package org.andresflamenco.mulg;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.graphics.Color;

public class MainActivity extends Activity {
    private static final String GAME_URL = "https://spacetag.github.io/html5-mulg/";
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(25, 25, 25));
        getWindow().setNavigationBarColor(Color.rgb(25, 25, 25));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(34, 34, 34));
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setSupportZoom(false);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                installPhoneLayoutAndControls();
            }
        });
        setContentView(webView);
        webView.loadUrl(GAME_URL);
    }

    private void installPhoneLayoutAndControls() {
        String js = "(function() {" +
            "if (document.getElementById('mulg-phone-pad')) return;" +
            "var style=document.createElement('style');" +
            "style.textContent=" +
            "'html,body{margin:0!important;padding:0!important;background:#222!important;color:#eee!important;overscroll-behavior:none;}' +" +
            "'#game{width:100%!important;max-width:420px!important;box-sizing:border-box;padding:10px!important;margin:0 auto!important;}' +" +
            "'#hud{font-size:12px!important;gap:4px;flex-wrap:wrap;}' +" +
            "'#board{margin:0 auto;touch-action:none;}' +" +
            "'#controls{flex-wrap:wrap;} #help{display:none;}' +" +
            "'#mulg-phone-pad{display:flex;justify-content:center;align-items:center;gap:22px;margin:16px auto 12px;max-width:320px;}' +" +
            "'.mulg-dir{width:62px;height:54px;border:1px solid #777;border-radius:10px;background:#444;color:#fff;font-size:25px;font-weight:bold;touch-action:none;user-select:none;-webkit-user-select:none;}' +" +
            "'.mulg-dir:active{background:#777;}' +" +
            "'.mulg-cross{display:grid;grid-template-columns:58px 58px 58px;grid-template-rows:52px 52px 52px;gap:3px;}' +" +
            "'.mulg-cross button{width:58px;height:52px;}' +" +
            "'#mulg-restart{height:48px;padding:0 14px;border:1px solid #777;border-radius:24px;background:#333;color:#fff;font-size:13px;}'";

        var pad = document.createElement('div');
        pad.id = 'mulg-phone-pad';
        var cross = document.createElement('div');
        cross.className = 'mulg-cross';

        function add(label, dir, row, col) {
            var b = document.createElement('button');
            b.className = 'mulg-dir';
            b.textContent = label;
            b.style.gridRow = row;
            b.style.gridColumn = col;
            var keyCode = {left:37, up:38, right:39, down:40}[dir];
            var set = function(v) {
                var handler = v ? document.onkeydown : document.onkeyup;
                if (handler) handler({keyCode:keyCode, which:keyCode, preventDefault:function(){}});
            };
            b.addEventListener('pointerdown', function(e) {
                e.preventDefault();
                b.setPointerCapture(e.pointerId);
                set(true);
            });
            ['pointerup','pointercancel','lostpointercapture'].forEach(function(ev) {
                b.addEventListener(ev, function() { set(false); });
            });
            cross.appendChild(b);
        }

        add('▲','up','1','2');
        add('◀','left','2','1');
        add('▶','right','2','3');
        add('▼','down','3','2');

        var restart = document.createElement('button');
        restart.id = 'mulg-restart';
        restart.textContent = 'REINICIAR';
        restart.addEventListener('click', function() {
            if (document.onkeyup) document.onkeyup({keyCode:82, which:82, preventDefault:function(){}});
        });

        pad.appendChild(cross);
        pad.appendChild(restart);
        var controls = document.getElementById('controls');
        if (controls && controls.parentNode) controls.parentNode.insertBefore(pad, controls.nextSibling);
        else document.getElementById('game').appendChild(pad);
    })();";

        webView.evaluateJavascript(js, null);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
