package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.base.AbstractAsyncFrame;
//CWK2-0058S後 追加行
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCP;
//CWK2-0058S後 追加行
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;

/**
 * <p>[概 要] 対応情報登録（BL・業拡[監視対象]） 及び 対応情報詳細機能で使用する
 *            フィルタポップアップメニューアイテムクリエイターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] この機能は監視業務専用の機能です。他の業務では使用されません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/08 CWK2-0047PT3 対応により追加。
 *            2007/02/21 CWK2-0058S後 画面間パラメータ・東西OPC識別CD設定漏れ改修。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/08 西村 正英 初版
 * @author 2007/02/21 上間 祐芳 CWK2-0058S後 対応
 */
public class SupportSituationOnChkFilterPopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportSituationOnChkFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportSituationOnChkFilterPopupMenuItemCreator() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     */
    public SupportSituationOnChkFilterPopupMenuItemCreator(AbstractFrame newParentFrame) {
        this.parentFrame = newParentFrame;
    }

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] フィルタ対象の場合は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 表示対象となるオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget instanceof ISupportSituationFilterMenuTarget) {

            // 表示対象となるオブジェクトを取得
            final ISupportSituationFilterMenuTarget target = (ISupportSituationFilterMenuTarget) newTarget;

            ArrayList menuItemList = new ArrayList(1);

            if (target.canVisibleSupportInfoSearchCondSetupCL()) {

                BaseMenuItem menuItem = new BaseMenuItem("対応情報表示");
                final SupportInfoSearchCondSetupCP cp = target.getSupportInfoSearchCondSetupCP();

                menuItem.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {

                                SupportInfoCP param = new SupportInfoCP();
                                param.setBillId(cp.getBillId());
                                param.setEigyoCd(cp.getEigyoCd());
                                param.setScCd(cp.getScCd());
                                param.setSitenCd(cp.getSitenCd());
                                param.setSotiId(cp.getSotiId());
                                param.setOpcSbtCd(cp.getOpcSbtCd());
                                param.setKeihoId(cp.getKeihoId());

                                SupportInfoCL nextFrame = new SupportInfoCL();
                                nextFrame.receiveParameter(param);
                                nextFrame.setVisible(true);
                                nextFrame.toFront();

                            }
                        });
                    }
                });

                menuItemList.add(menuItem);

            }

            // 対応情報登録（BL・業拡[監視対象]）1/2画面が表示可能な場合
            if (target.canVisibleSeBlExbizMonitorTarget1CL()) {

                BaseMenuItem menuItem = new BaseMenuItem("対応発行・表示");

                menuItem.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                //CWK2-0058S後 追加開始
                                //遷移先画面はCPの東西OPC識別CDを参照するため
                                //BOの東西OPC識別CDに設定されている値を
                                //CPの東西OPC識別CDに設定する。
                                SupportEntryCP supportEntryCP = target.getSupportEntryCP();
                                SupportEntryBO supportEntryBO = supportEntryCP.getEntryData();
                                //BOからCPへ設定
                                supportEntryCP.setOpcSbtCd(supportEntryBO.getOpcSbtCd());
                                //CWK2-0058S後 追加終了

                                // 対応発行管理処理を非同期で行う為のスレッド開始
                                SupportIssueManagementThread thread;
                                //CWK2-0058S後 修正開始
//                                thread = new SupportIssueManagementThread((AbstractAsyncFrame)parentFrame,
//                                                                          target.getSupportEntryCP());
                                thread = new SupportIssueManagementThread((AbstractAsyncFrame)parentFrame,
                                                                            supportEntryCP);
                                //CWK2-0058S後 修正開始
                                thread.start();

                            }
                        });
                    }
                });

                menuItemList.add(menuItem);

            }

            int maxSize = menuItemList.size();
            if (maxSize <= 0) {

                return null;

            } else if (maxSize == 1) {

                BaseMenuItem item = (BaseMenuItem) menuItemList.get(0);
                item.setText("対応状況");
                return item;

            } else {

                BaseMenu menu = new BaseMenu("対応状況");
                for (int i = 0; i < maxSize; i++) {
                    menu.add((BaseMenuItem) menuItemList.get(i));
                }
                return menu;

            }

        }

        return null;
    }
}

/*
 * $Log: SupportSituationOnChkFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */