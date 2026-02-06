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
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「作業警報判別」クリエイターです。</p>
 * <p>[詳 細] 作業警報判別メニューアイテムを
 *            <code>IWorkAlarmJudgeFilterMenuTarget</code> の <code>#canVisibleWorkAlarmJudge()</code>
 *            より判定し作成します。
 *            対象が <code>IWorkAlarmJudgeFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「作業警報判別」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2020/02/04 III-V2-1 新規</p>
 * <p>Copyright(c) 2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2020/02/04 鈴木 蒼也 III-V2-1 新規
 * @see IWorkAlarmJudgeFilterMenuTarget
 */
public final class WorkAlarmJudgeFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * メニューアイテム「作業警報判別」表示対象です。
     */
    private IWorkAlarmJudgeFilterMenuTarget target;
    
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

        if (newTarget != null
                        && newTarget instanceof IWorkAlarmJudgeFilterMenuTarget) {
            // 対象が作業警報判別のアイテム表示対象のとき

            this.target = (IWorkAlarmJudgeFilterMenuTarget) newTarget;

            BaseMenuItem item = null;

            // 表示条件の判定
            // お客様端末であった場合には、メニューアイテム「作業警報判別」を生成しない。
            if (target.canVisibleWorkAlarmJudge()) {

                item = new BaseMenuItem("作業警報判別");

                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                IWorkAlarmJudgeCP workAlarmJudgeCP = target
                                                .getWorkAlarmJudgeCP();
                                IExternalSystemUrlCallBack callBack = workAlarmJudgeCP
                                                .getExternalSystemUrlCallBack();
                                
                                if (MHH.isDebug()) {
                                    MHH.debug("作業警報判別支援機能起動要求処理開始（他システム連携機能 Ｗｅｂ起動処理）");
                                    MHH.debug("引継ぎ情報：警報ＩＤ（必須）は" + workAlarmJudgeCP.getKeihoId() + "です。");
                                    MHH.debug("引継ぎ情報：東西ＯＰＣ識別ＣＤ（必須）は" + workAlarmJudgeCP.getOpcsbtCd() + "です。");
                                }
                                
                                try {
                                    int code = SsoBrowserLauncher
                                        .launchWorkAlarmJudge(
                                            workAlarmJudgeCP.getOpcsbtCd(),
                                            workAlarmJudgeCP.getKeihoId());

                                    if (callBack != null) {
                                        // 返却されたコードを通知
                                        callBack.callBackExternalSystemUrlCode(code);
                                    }
                                } catch (Exception e) {
                                    if (callBack != null) {
                                        // 例外を通知
                                        callBack.callBackExternalSystemUrlException(e);
                                    }
                                }
                            }
                        });
                    }
                });

                return item;
            }
        }

        // 対象が作業警報判別のメニューアイテム表示対象外のとき
        return null;
    }
}

/*
 * $Log$
 */