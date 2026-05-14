package jp.co.ntt_f.ops.client.common.gui.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;


/**
 * <p>[概 要] 汎用フィルタポップアップメニューのメニューアイテム「ＣＡＤ情報表示」クリエイターです。</p>
 * <p>[詳 細] ＣＡＤ情報表示メニューアイテムを
 *            <code>ICADInfoDispFilterMenuTarget</code> の <code>#canVisibleCADInfoDisp()</code>
 *            より判定し作成します。
 *            対象が <code>ICADInfoDispFilterMenuTarget</code> の実装されていない
 *            インスタンスのときはメニューアイテム「ＣＡＤ情報表示」を作成しません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8</p>
 * <p>[履 歴] 2017/04/19 III-V1-5-9 変更
 *              2026/02/09 IV-V1-2-1 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 福井 紀隆
 * @author 2017/04/19 鈴木 蒼也 III-V1-5-9 変更
 * @author 2026/02/09 金 スヒョン IV-V1-2-1 変更
 * @see ICADInfoDispFilterMenuTarget
 */
public final class CADInfoDispFilterPopupMenuItemCreator implements
                IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CADInfoDispFilterPopupMenuItemCreator.java,v 1.2 2017/05/26 07:27:11 soya.suzuki Exp $";

    /**
     * メニューアイテム「ＣＡＤ情報表示」表示対象です。
     */
    private ICADInfoDispFilterMenuTarget target;


    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget != null
                        && newTarget instanceof ICADInfoDispFilterMenuTarget) {
            // 対象がＣＡＤ情報表示のアイテム表示対象のとき

            this.target = (ICADInfoDispFilterMenuTarget) newTarget;

            BaseMenuItem item = null;

            if (target.canVisibleCADInfoDisp()) {

                // ＣＡＤ情報表示画面の制限は無し
                // よって引渡しパラメータのチェックは
                // メニューアイテム「ＣＡＤ情報表示」クリエイターではチェックしない.
                // III-V1-5-9変更行
                //item = new BaseMenuItem("Ｐ－ＣＡＤ");
                // IV-V1-2-1 変更行
                //item = new BaseMenuItem("ＣＡＤ情報表示");
                item = new BaseMenuItem("図面管理");

                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                ICADInfoDispCP fixtimeMeasDispFuncCP = target
                                                .getCADInfoDispCP();
                                IExternalSystemUrlCallBack callBack = fixtimeMeasDispFuncCP
                                                .getExternalSystemUrlCallBack();
                                try {
                                    int code = SsoBrowserLauncher
                                                    .launchCADInfoDisp();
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

        // 対象がＣＡＤ情報表示のメニューアイテム表示対象外のとき
        return null;
    }
}

/*
 * $Log: CADInfoDispFilterPopupMenuItemCreator.java,v $
 * Revision 1.2  2017/05/26 07:27:11  soya.suzuki
 * III-V1-5-9 変更 コーディング完了
 *
 */