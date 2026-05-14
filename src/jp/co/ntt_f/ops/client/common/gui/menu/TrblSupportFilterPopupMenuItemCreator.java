package jp.co.ntt_f.ops.client.common.gui.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「故障対応サポート」クリエイターです。</p>
 * <p>[詳 細] 故障対応サポートメニューアイテムを
 *            <code>ITrblSupportFilterMenuTarget</code> の <code>#canVisibleBilInfo()</code>
 *            より判定し作成します。
 *            対象が <code>ITrblSupportFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「故障対応サポート」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2009/08/19 v4-3-2 新規 <br>
 *            2026/04/13 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2009,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2009/08/19 阿部 雄太 初版
 * @author 2026/04/13 金 スヒョン IV-V1-2-1 変更
 * @see IBilInfoFilterMenuTarget
 */
public final class TrblSupportFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblSupportFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メニューアイテム「故障対応サポート」表示対象です。
     */
    private ITrblSupportFilterMenuTarget target;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TrblSupportFilterPopupMenuItemCreator.class);

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null && newTarget instanceof ITrblSupportFilterMenuTarget) {
            // 対象が故障対応サポートのアイテム表示対象のとき

            this.target = (ITrblSupportFilterMenuTarget) newTarget;

            BaseMenuItem item = null;

            // 表示条件の判定
            // お客様端末であった場合には、メニューアイテム「故障対応サポート」を生成しない。
            if (target.canVisibleTrblSupport()) {

                // IV-V1-2-1 変更行
                //item = new BaseMenuItem("故障対応サポート");
                item = new BaseMenuItem("代替ユニット検索");

                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                ITrblSupportCP trblSupportCP = target.getTrblSupportCP();
                                IExternalSystemUrlCallBack callBack = trblSupportCP
                                                .getExternalSystemUrlCallBack();

                                if (MHH.isDebug()) {
                                    MHH.debug("保守支援Web・故障対応サポート起動要求処理開始（他システム連携機能 Ｗｅｂ起動処理）");
                                    MHH.debug("引継ぎ情報：監視装置ＩＤ（必須）は" + trblSupportCP.getSotiId() + "です。");
                                    MHH.debug("引継ぎ情報：警報ＩＤ（任意）は" + trblSupportCP.getKeihoId() + "です。");
                                    MHH.debug("引継ぎ情報：東西ＯＰＣ識別ＣＤ（必須）は" + trblSupportCP.getOpssbtCd() + "です。");
                                }

                                try {
                                    int code = SsoBrowserLauncher.launchTrblSupport(
                                         trblSupportCP.getSotiId(),
                                         trblSupportCP.getKeihoId(),
                                         trblSupportCP.getOpssbtCd());
                                    if (callBack != null) {
                                        // 返却されたコードを通知
                                        callBack
                                            .callBackExternalSystemUrlCode(code);
                                    }
                                } catch (Exception e) {
                                    if (callBack != null) {
                                        // 例外を通知
                                        callBack
                                            .callBackExternalSystemUrlException(e);
                                    }
                                }
                                if (MHH.isDebug()) {
                                    MHH.debug("保守支援Web・故障対応サポート起動要求処理終了（他システム連携機能 Ｗｅｂ起動処理）");
                                }
                            }
                        });
                    }
                });

                return item;
            }
        }

        // 対象がビル情報のメニューアイテム表示対象外のとき
        return null;
    }
}

/*
 * $Log: TrblSupportFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */