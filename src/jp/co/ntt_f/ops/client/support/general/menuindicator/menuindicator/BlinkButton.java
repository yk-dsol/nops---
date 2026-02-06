package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 点滅するボタンです。</p>
 * <p>[詳 細] このボタンは点滅停止状態、点灯状態、消灯状態で３種類のテキストを設定する事ができます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public final class BlinkButton extends BaseButton implements IBlinkObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BlinkButton.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BlinkButton.class);

    /**
     * 点滅停止時に表示されているテキストです。
     */
    private String defaultText = "";

    /**
     * 点灯時に表示されるテキストです。
     */
    private String lightupText = "";

    /**
     * 消灯時に表示されるテキストです。
     */
    private String blackoutText = "";

    /**
     * このボタンの点滅可／点滅不可を表すです。
     */
    private boolean blinkFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BlinkButton() {
    }

    /**
     * <p>[概 要] 点滅可能な場合点滅を一回行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void blink() {
        if (getText() != lightupText) {
            blink(STATE_LIGHTUP);
        } else {
            blink(STATE_BLACKOUT);
        }
    }

    /**
     * <p>[概 要] 点滅可能な場合、ボタン点灯状態を引数で指定された状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param state 点灯状態フラグ
     */
    public void blink(int state) {
        if (isBlink()) {
            if (state == STATE_LIGHTUP) {
                setText(lightupText);
            } else if (state == STATE_BLACKOUT) {
                setText(blackoutText);
            }
        }
    }

    /**
     * <p>[概 要] 停止状態にします。</p>
     * <p>[詳 細] 停止状態を表すテキストに変更し、点滅を停止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void stop() {
        setText(defaultText);
        blinkFlg = false;
    }

    /**
     * <p>[概 要] デフォルト（点滅動作停止時）のテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDefaultIcon 通常状態で表示させるテキスト
     */
    public void setDefaultText(String newDefaultIcon) {
        defaultText = newDefaultIcon;
        stop();
    }

    /**
     * <p>[概 要] 点灯時に表示されるテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLightingIcon 点灯状態で表示させるテキスト
     */
    public void setLightupText(String newLightingIcon) {
        lightupText = newLightingIcon;
    }

    /**
     * <p>[概 要] 消灯時に表示されるテキストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExtinctionText 消灯状態で表示させるテキスト
     */
    public void setBlackoutText(String newExtinctionText) {
        blackoutText = newExtinctionText;
    }

    /**
     * <p>[概 要] このボタンの点滅可／不可状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 点滅可／不可フラグ
     */
    public boolean isBlink() {
        return blinkFlg;
    }

    /**
     * <p>[概 要] 点滅可／不可フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlinkFlg 点滅可／不可フラグ
     */
    public void setBlinkFlg(boolean newBlinkFlg) {
        blinkFlg = newBlinkFlg;
    }
}

/*
 * $Log: BlinkButton.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */