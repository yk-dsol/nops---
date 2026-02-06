package jp.co.ntt_f.ops.client.support.general.menuindicator.menuindicator;

import javax.swing.Icon;
import javax.swing.ImageIcon;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.ClientCommonPathConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 点滅するインジケータです。</p>
 * <p>[詳 細] このインジケータは点滅停止状態、点灯状態、消灯状態を表す３種類のアイコンを設定する事ができます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public final class BlinkIndicator extends BaseLabel implements IBlinkObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BlinkIndicator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BlinkIndicator.class);

    /**
     * 透明なアイコンです。
     */
    private static final Icon INVISIBLE_ICON
        = new ImageIcon(ClientCommonPathConstants.IMAGE_PATH + ClientUtil.FILE_SEPARATOR + "non_disp.gif");

    /**
     * 点滅停止時に表示されているアイコンです。
     */
    private Icon defaultIcon = null;

    /**
     * 点灯時に表示されるアイコンです。
     */
    private Icon lightupIcon = null;

    /**
     * 消灯時に表示されるアイコンです。
     */
    private Icon blackoutIcon = null;

    /**
     * このインジケータの点滅可／点滅不可を表すです。
     */
    private boolean blinkFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 初期状態はブリンク停止とし、透明なアイコンが設定されます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BlinkIndicator() {
        defaultIcon = INVISIBLE_ICON;
        stop();
    }

    /**
     * <p>[概 要] 点滅可能な場合点滅を一回行ないます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void blink() {
        if (getIcon() != lightupIcon) {
            blink(STATE_LIGHTUP);
        } else {
            blink(STATE_BLACKOUT);
        }
    }

    /**
     * <p>[概 要] 点滅可能な場合、インジケータ点灯状態を引数で指定された状態に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param state 点灯状態フラグ
     */
    public void blink(int state) {
        if (isBlink()) {
            if (state == STATE_LIGHTUP) {
                setIcon(lightupIcon);
            } else if (state == STATE_BLACKOUT) {
                setIcon(blackoutIcon);
            }
        }
    }

    /**
     * <p>[概 要] 停止状態にします。</p>
     * <p>[詳 細] 停止状態を表すアイコンに変更し、点滅を停止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void stop() {
        setIcon(defaultIcon);
        blinkFlg = false;
    }

    /**
     * <p>[概 要] デフォルト（点滅動作停止時）のアイコンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDefaultIcon 通常状態で表示させるアイコン
     */
    public void setDefaultIcon(Icon newDefaultIcon) {
        defaultIcon = newDefaultIcon;
    }

    /**
     * <p>[概 要] 点灯時に表示されるアイコンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLightingIcon 点灯状態で表示させるアイコン
     */
    public void setLightupIcon(Icon newLightingIcon) {
        lightupIcon = newLightingIcon;
    }

    /**
     * <p>[概 要] 消灯時に表示されるアイコンを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExtinctionIcon 消灯状態で表示させるアイコン
     */
    public void setBlackoutIcon(Icon newExtinctionIcon) {
        blackoutIcon = newExtinctionIcon;
    }

    /**
     * <p>[概 要] このインジケータの点滅可／不可状態を返します。</p>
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
 * $Log: BlinkIndicator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */