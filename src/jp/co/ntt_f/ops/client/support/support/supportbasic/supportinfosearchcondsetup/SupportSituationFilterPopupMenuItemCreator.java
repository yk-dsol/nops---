package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// CWK2-0047 FC 削除行
//import java.text.SimpleDateFormat;
//CWK2-0004MA 削除開始
//// CWK2-0076 PT2 追加行
//import java.text.SimpleDateFormat;
//CWK2-0004MA 削除終了
import java.util.ArrayList;
//CWK2-0004MA 削除開始
//// CWK2-0076 PT2 追加行
//import java.util.Date;
//CWK2-0004MA 削除終了
// CWK2-0047 FC 削除行
//import java.util.Date;

import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

// CWK2-0047 FC 追加行
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
//CWK2-0058S後 追加行
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget.SeBlExbizMonitorTarget1CL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCP;
//CWK2-0058S後 追加行
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;

/**
 * <p>[概 要] 対応情報検索条件設定メニューアイテムクリエイター。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/10 CWK2-0053 SI4 対応。
 *            2006/04/29 CWK2-0139 SP 対応。
 *            2006/05/10 CWK2-0047 FC 対応。
 *            2006/06/05 CWK2-0076 PT2 バグ修正。
 *            2006/07/25 CWK2-0004MA 対応。
 *            2006/08/08 CWK2-0047PT3 対応。
 *            2007/02/21 CWK2-0058S後 画面間パラメータ・東西OPC識別CD設定漏れ改修。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/04/10 山中 泉 CWK2-0053 SI4 バグ修正
 * @author 2006/04/29 内海 淳 CWK2-0139 SP 対応
 * @author 2006/05/10 山中 泉 CWK2-0047 FC 対応
 * @author 2006/06/05 相原 淳二 CWK2-0076 PT2 バグ修正
 * @author 2006/07/25 内海 淳 CWK2-0004MA 対応
 * @author 2006/08/08 西村 正英 CWK2-0047PT3 対応
 * @author 2007/02/21 上間 祐芳 CWK2-0058S後 対応
 */
public class SupportSituationFilterPopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportSituationFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 対象オブジェクトです。
     */
    private ISupportSituationFilterMenuTarget target;

    // CWK2-0047 FC 追加開始
    /**
     * 呼び出し元画面です。
     */
    private AbstractFrame parentFrame = null;
    // CWK2-0047 FC 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public SupportSituationFilterPopupMenuItemCreator() {
    }

    // CWK2-0047 FC 追加開始
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 呼び出し元画面
     */
    public SupportSituationFilterPopupMenuItemCreator(AbstractFrame newParentFrame) {
        setParentFrame(newParentFrame);
    }

    /**
     * <P>[概 要] 親画面のフレームを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newParentFrame 呼び出し元画面
     */
    public void setParentFrame(AbstractFrame newParentFrame) {
        parentFrame = newParentFrame;

    }
    // CWK2-0047 FC 追加終了

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget instanceof ISupportSituationFilterMenuTarget) {
            // 対象が対応情報検索条件設定アイテム表示対象のとき

            this.target = (ISupportSituationFilterMenuTarget) newTarget;

            // ポップアップメニュー内に表示するアイテムのリスト
            ArrayList items = new ArrayList(1);

            // 表示可能であるかを判定
            if (target.canVisibleSupportInfoSearchCondSetupCL()) {
                // 対応情報検索条件設定画面が表示可能の場合

                BaseMenuItem item = new BaseMenuItem("対応情報表示");
                final SupportInfoSearchCondSetupCP cp = target.getSupportInfoSearchCondSetupCP();

                if (target.getClass().getName().indexOf("RegIntMeasDispFilterMenuTarget") > -1) {
                    item.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            SwingUtilities.invokeLater(new Runnable() {
                                public void run() {
                                    SupportInfoSearchCondSetupCL frame = SupportInfoSearchCondSetupCL.getInstance();
                                    // CWK2-0047 FC 修正開始
//                                    if (!frame.isEnabled()) {
                                    if (frame.isShowing()) {
                                    // CWK2-0047 FC 修正終了
                                        // インスタンスが作成されていて、不活性の場合、エラー。
                                        // CWK2-0047 FC 修正開始
//                                        BaseDialog dialog = BaseDialog.createDialog(null,
//                                                "対応情報検索条件設定",
//                                                new SimpleDateFormat("MM'/'dd' 'HH':'mm").format(new Date()),
//                                                DialogConstants.BUTTON_KIND_OK,
//                                                DialogConstants.MESSAGE_KIND_WARNING,
//                                                "CF11002");
                                        BaseDialog dialog = BaseDialog.createDialog(parentFrame,
                                                "対応情報検索条件設定", null, DialogConstants.BUTTON_KIND_OK,
                                                DialogConstants.MESSAGE_KIND_WARNING, "CF11005");
                                        // CWK2-0047 FC 修正終了
                                        dialog.showDialog();
                                    } else {
                                        // 画面間パラメータを渡す
                                        frame.receiveParameter(cp);
                                        frame.setVisible(true);
                                        frame.toFront();
                                    }
                                }
                            });
                        }
                    });
                } else {
                    item.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            SwingUtilities.invokeLater(new Runnable() {
                                public void run() {
                                    SupportInfoCL nextFrame = new SupportInfoCL();
                                    SupportInfoCP param = new SupportInfoCP();
                                    param.setBillId(cp.getBillId()); // ビルIDを設定
                                    param.setEigyoCd(cp.getEigyoCd()); // 県域支店CDを設定
                                    param.setScCd(cp.getScCd()); // サービスセンタCDを設定
                                    param.setSitenCd(cp.getSitenCd()); // ブロック支店CDを設定
                                    param.setSotiId(cp.getSotiId()); // 監視装置IDを設定
                                    param.setOpcSbtCd(cp.getOpcSbtCd()); // 東西OPC区分CDを設定
                                    // CWK2-0053 SI4 追加開始
                                    param.setKeihoId(cp.getKeihoId()); // 警報IDを設定
                                    // CWK2-0053 SI4 追加終了

                                    nextFrame.receiveParameter(param);
                                    nextFrame.setVisible(true);
                                    nextFrame.toFront();
                                }
                            });
                        }
                    });
                }

                // ポップアップメニュー表示アイテムリストに追加
                items.add(item);
            }

            // 表示可能であるかを判定
            if (target.canVisibleSeBlExbizMonitorTarget1CL()) {
                // 対応情報登録（BL・業拡[監視対象]）1/2画面が表示可能の場合

                //CWK2-0139SP 修正
                //BaseMenuItem item = new BaseMenuItem("対応情報発行");
                // CWK2-0047PT3 修正開始
//                BaseMenuItem item = new BaseMenuItem("対応発行・表示");
                BaseMenuItem item = new BaseMenuItem("対応発行");
                // CWK2-0047PT3 修正終了
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                // CWK2-0076 PT2 追加開始
                                // F010601 対応情報登録(BL・業拡[監視対象])1/2 が表示中か判定する。
                                String[] msgId = SeBlExbizMonitorTarget1CL.getAlarmMessageId();
                                if (msgId[0].length() > 0) {
//                                    SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                                    BaseDialog dialog = BaseDialog.createDialog(parentFrame,
//                                            parentFrame.getTitle(),
//                                            sdf.format(new Date()),
//                                            DialogConstants.BUTTON_KIND_OK,
//                                            DialogConstants.MESSAGE_KIND_WARNING,
//                                            msgId[0]);
//                                    dialog.showDialog();
                                } else {
                                    //CWK2-0058S後 追加開始
                                    //遷移先画面はCPの東西OPC識別CDを使用するが
                                    //監視系の画面と設定項目をあわせるためにBOの東西OPC識別CDにも
                                    //CPが持っている東西OPC識別CDの値を設定しておく。
                                    SupportEntryCP supportEntryCP = target.getSupportEntryCP();
                                    SupportEntryBO supportEntryBO = supportEntryCP.getEntryData();
                                    //CPからBOへ設定
                                    supportEntryBO.setOpcSbtCd(supportEntryCP.getOpcSbtCd());
                                    //CWK2-0058S後 追加終了

                                    //対応情報登録画面
                                    SeBlExbizMonitorTarget1CL frame = SeBlExbizMonitorTarget1CL.getInstance();
                                    // 画面間パラメータを渡す
                                    //CWK2-0058S後 修正開始
//                                    frame.receiveParameter(target.getSupportEntryCP());
                                    frame.receiveParameter(supportEntryCP);
                                    //CWK2-0058S後 修正終了
                                    frame.setVisible(true);
                                    frame.toFront();
                                }
//                                SeBlExbizMonitorTarget1CL frame = new SeBlExbizMonitorTarget1CL();
//
//                                // 画面間パラメータを渡す
//                                frame.receiveParameter(target.getSupportEntryCP());
//
//                                frame.setVisible(true);
//                                frame.toFront();
                                // CWK2-0076 PT2 追加終了
                            }
                        });
                    }
                });
                // ポップアップメニュー表示アイテムリストに追加
                items.add(item);
            }

            // ポップアップメニュー内のアイテムの数を取得
            int size = items.size();
            if (size == 0) {
                // アイテムがない場合
                return null;

            } else if (size == 1) {
                BaseMenuItem item = (BaseMenuItem) items.get(0);
                item.setText("対応状況");
                return item;
            } else {

                BaseMenu menu = new BaseMenu("対応状況");
                for (int i = 0; i < size; i++) {
                    menu.add((BaseMenuItem) items.get(i));
                }
                return menu;
            }
        }
        return null;
    }
}

/*
 * $Log: SupportSituationFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */