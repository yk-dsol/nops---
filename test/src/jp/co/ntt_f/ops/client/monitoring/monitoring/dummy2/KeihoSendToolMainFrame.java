package jp.co.ntt_f.ops.client.monitoring.monitoring.dummy2;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;

import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.client.monitoring.control.commonitormanage.MonitorInfoManageCsMessageDispatcher;

//Ｂ系装置
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.IBkupEquipInfoCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.IBkupEquipInfoFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;

//ＥＮＧ
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.IEngManageInfoDispFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispFilterPopupMenuItemCreator;

//多発一覧
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.IManyAlarmMaskListCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.IManyAlarmMaskListFilterMenuTarget;
import jp.co.ntt_f.ops.client.monitoring.monitoring.manyalarmmasklist.manyalarmmasklist.ManyAlarmMaskListFilterPopupMenuItemCreator;

//収容
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.IAccomInfoDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.IAccomInfoDetailFilterMenuTarget;

//停電
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.IPowerfailInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.IPowerfailInfoDispFilterMenuTarget;

// マクロ警報
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispFilterPopupMenuItemCreator;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.IMacroAlarmCondDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.IMacroAlarmCondDispFilterMenuTarget;
import jp.co.ntt_f.ops.common.constants.BkeiFlgConstants;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteisbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmMeasBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmTimeThresholdBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;

//ダミーＰＯＰＵＰ
import javax.swing.JMenuItem;
import javax.swing.border.TitledBorder;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * @author 奥羽 修一
 */
public final class KeihoSendToolMainFrame extends AbstractMonitoringFrame {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * Ｂ系警報発生状況一覧画面ボタンです。
     */
    private BaseButton btn非同期発生警報;

    /**
     * 停電監視画面ボタンです。
     */
    private BaseButton btn非同期ビル停電;
    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 画面単位のファンクションＩＤです。
     *
     */
    private static final String FUNCTION_ID = "MonitoringClientMenuFrame";

    int count装置ID = 2081;
    int count発生警報ID = 1000;
    int count復旧警報ID = 1000;
    int count警報内容CD = 10;
    int hidoukiFlg = 0;
    JRadioButton button1;
    JRadioButton button3;
    JComboBox combo;
    JComboBox comboTaiouBunrui;
    JComboBox comboBilSoti;
    JCheckBox keihoMask;
    JCheckBox manyAlarmMask;
    JCheckBox teidenMask;
    JCheckBox taiouExist;
    BaseButton btnSendStateChange;
    BaseTextField stateChangeKeihouId;
    BaseTextField keihoCount; // Mantis620
    JRadioButton btnStateChange1;
    JRadioButton btnStateChange2;
    JRadioButton btnStateChange3;
    JRadioButton btnHehu1;
    JRadioButton btnHehu2;
    JCheckBox powerFailTokuiMark;
    JCheckBox billTokuiMark;
    JCheckBox sotiTokuiMark;
    JCheckBox keihoTokuiMark;
    JCheckBox keihoListSecond;

    private static String[][] bilSoti = {{"Ａビル","装置１"},
            {"Ａビル","装置２"},
            {"Ｂビル","装置３"},
            {"Ｃビル","装置４"}
    };
    
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(KeihoSendToolMainFrame.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihoSendToolMainFrame() {
        super(true, true, 992);
        initialize();
    }


    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        //******* 初期設定 *******//
        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);
        // タイトル
        this.setTitle("奥羽メニュー");
        // 位置とサイズを設定(VisualEditorでは動的な処理を認識しない為、下記を規約とする)
        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
        this.setBounds(0, 0, 992, 400);
        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 992, 226));
        this.setContentPane(getMainPanel());
        
//        String[] bilSoti = {"Ａビル  装置１","Ａビル  装置２","Ｂビル  装置３","Ｂビル  装置４"};
        comboBilSoti = new JComboBox();
        for (int i=0; i< bilSoti.length ; i++){
            comboBilSoti.addItem(bilSoti[i][0]+"　" +bilSoti[i][1]);
        }
        comboBilSoti.setBounds(10, 10, 200, 25);
        mainPanel.add(comboBilSoti);
        
        mainPanel.add(getHidoukiKeihoPanel());
        
        
//        ClientCommonInfo.getInstance().setTermId("127.0.0.3");
//        ClientCommonInfo.getInstance().setEastOpcSvreFlag(3);
//        ClientCommonInfo.getInstance().setEastOpcSvreFlag(5);
//      ClientCommonInfo.getInstance().setEastOpcSvreFlag(4);
//      ClientCommonInfo.getInstance().setEastOpcSvreFlag(2);
//      ClientCommonInfo.getInstance().setEastOpcSvreFlag(1);
//      ClientCommonInfo.getInstance().setEastOpcSvreFlag(0);
//        ClientCommonInfo.getInstance().setWestOpcSvreFlag(3);
//        ClientCommonInfo.getInstance().setWestOpcSvreFlag(5);

    }
    
    /**
     * @return
     */
    private BasePanel getHidoukiKeihoPanel() {
        BasePanel hidoukiKeihoPanel = new BasePanel();
        hidoukiKeihoPanel.setBounds(10,40,860,240);
        hidoukiKeihoPanel.setLayout(null);
        hidoukiKeihoPanel.setBorder(new TitledBorder("非同期警報・状態変化"));
        
        String[] keihoSbt = {"ＳＭＪ","ＭＪ","ＭＮ","ＳＴ","通信異常"};
        combo = new JComboBox(keihoSbt);
        combo.setBounds(10, 22, 100, 25);
        hidoukiKeihoPanel.add(combo);

        String[] taiouBunrui = {"","０報","初報","駆付要","やばい"};
        comboTaiouBunrui = new JComboBox(taiouBunrui);
        comboTaiouBunrui.setBounds(150, 22, 100, 25);
        hidoukiKeihoPanel.add(comboTaiouBunrui);


        ButtonGroup group = new ButtonGroup();

        //★★★★★★★★
        powerFailTokuiMark = new BaseCheckBox("停電特異情報有りマーク");
        powerFailTokuiMark.setBounds(80, 130, 160, 25);
        hidoukiKeihoPanel.add(powerFailTokuiMark);

        billTokuiMark = new BaseCheckBox("ビル特異情報有りマーク");
        billTokuiMark.setBounds(240, 130, 160, 25);
        hidoukiKeihoPanel.add(billTokuiMark);
        sotiTokuiMark = new BaseCheckBox("装置特異情報有りマーク");
        sotiTokuiMark.setBounds(400, 130, 160, 25);
        hidoukiKeihoPanel.add(sotiTokuiMark);
        keihoTokuiMark = new BaseCheckBox("警報特異情報有りマーク");
        keihoTokuiMark.setBounds(560, 130, 160, 25);
        hidoukiKeihoPanel.add(keihoTokuiMark);
        keihoListSecond = new BaseCheckBox("警報リスト2件");
        keihoListSecond.setBounds(720, 130, 140, 25);
        hidoukiKeihoPanel.add(keihoListSecond);

        button1 = new BaseRadioButton("M系");
        button1.setBounds(10, 45, 50, 25);
        button1.setSelected(true);
        BaseRadioButton button2 = new BaseRadioButton("B系");
        button2.setBounds(100, 45, 50, 25);
        group.add(button1);
        group.add(button2);
        hidoukiKeihoPanel.add(button1);
        hidoukiKeihoPanel.add(button2);

        ButtonGroup group2 = new ButtonGroup();
        button3 = new BaseRadioButton("確認要");
        button3.setBounds(10, 70, 80, 25);
        button3.setSelected(true);
        BaseRadioButton button4 = new BaseRadioButton("確認不要");
        button4.setBounds(100, 70, 100, 25);
        group2.add(button3);
        group2.add(button4);
        hidoukiKeihoPanel.add(button3);
        hidoukiKeihoPanel.add(button4);

        keihoMask = new BaseCheckBox("警報マスク");
        keihoMask.setBounds(10, 100, 100, 25);
        hidoukiKeihoPanel.add(keihoMask);
        manyAlarmMask = new BaseCheckBox("多発マスク");
        manyAlarmMask.setBounds(120, 100, 100, 25);
        hidoukiKeihoPanel.add(manyAlarmMask);
        teidenMask = new BaseCheckBox("停電マスク");
        teidenMask.setBounds(225, 100, 100, 25);
        hidoukiKeihoPanel.add(teidenMask);

        taiouExist = new BaseCheckBox("対応有");
        taiouExist.setBounds(10, 130, 100, 25);
        hidoukiKeihoPanel.add(taiouExist);

        BaseLabel keihoCountText = new BaseLabel("警報数：");
        keihoCountText.setBounds(15, 160, 60, 25);
        hidoukiKeihoPanel.add(keihoCountText);
        keihoCount = new BaseTextField();
        keihoCount.setLimitLen(5, true);
        keihoCount.setBounds(80, 160, 50, 25);
        keihoCount.setText("1");
        hidoukiKeihoPanel.add(keihoCount);
        hidoukiKeihoPanel.add(getBtn非同期発生警報(), null);
        
        stateChangeKeihouId = new BaseTextField();
        stateChangeKeihouId.setLimitLen(30, false);
        stateChangeKeihouId.setBounds(230, 190, 200, 25);
        hidoukiKeihoPanel.add(stateChangeKeihouId, null);
        hidoukiKeihoPanel.add(getBtnSendStateChange(), null);

        hidoukiKeihoPanel.add(getBtn非同期ビル停電(), null);

        ButtonGroup group3 = new ButtonGroup();
        btnStateChange1 = new BaseRadioButton("通常");
        btnStateChange1.setBounds(400, 45, 80, 25);
        btnStateChange1.setSelected(true);
        btnStateChange2 = new BaseRadioButton("M系異常");
        btnStateChange2.setBounds(490, 45, 80, 25);
        btnStateChange3 = new BaseRadioButton("B系監視中");
        btnStateChange3.setBounds(580, 45, 80, 25);
        group3.add(btnStateChange1);
        group3.add(btnStateChange2);
        group3.add(btnStateChange3);
        hidoukiKeihoPanel.add(btnStateChange1, null);
        hidoukiKeihoPanel.add(btnStateChange2, null);
        hidoukiKeihoPanel.add(btnStateChange3, null);

        ButtonGroup group4 = new ButtonGroup();
        btnHehu1 = new BaseRadioButton("発生");
        btnHehu1.setBounds(250, 70, 80, 25);
        btnHehu1.setSelected(true);
        btnHehu2 = new BaseRadioButton("復旧");
        btnHehu2.setBounds(350, 70, 80, 25);
        group4.add(btnHehu1);
        group4.add(btnHehu2);
        hidoukiKeihoPanel.add(btnHehu1, null);
        hidoukiKeihoPanel.add(btnHehu2, null);
        return hidoukiKeihoPanel;
    }

    private BaseButton getBtn非同期発生警報() {
        if (btn非同期発生警報 == null) {
            btn非同期発生警報 = new BaseButton("非同期発生警報送信");
        btn非同期発生警報.setBounds(150, 160, 200, 25);
        btn非同期発生警報.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    System.gc();
                    MonitorInfoManageCsMessageDispatcher.getInstance().dispatch(
                            create非同期発生警報());
//                  }

                } catch (Exception ex) {
                    ex.printStackTrace();
                } finally {
                }
            }
        });
        }
        return btn非同期発生警報;
    }

    private BaseButton getBtn非同期ビル停電() {
        if (btn非同期ビル停電 == null) {
            btn非同期ビル停電 = new BaseButton("非同期ビル停電管理電文送信");
            btn非同期ビル停電.setBounds(330, 100, 250, 25);
            btn非同期ビル停電.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    System.gc();
                    MonitorInfoManageCsMessageDispatcher.getInstance().dispatch(
                        createビル停電管理電文());
//                  }

                } catch (Exception ex) {
                    ex.printStackTrace();
                } finally {
                }
            }
        });
        }
        return btn非同期ビル停電;
    }

    /**
     * <p>[概 要] 非同期発生警報電文を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 非同期発生警報電文
     */
    private AlarmBO create非同期発生警報() {
        AlarmBO bo = new AlarmBO();

        // 電文ID
        bo.setMessageId(AlarmBO.MESSAGE_ID);
        // 電文種別設定
        bo.setMessageKind(1);
        // ブロック支店CD
        bo.setSitenCd(1);
        // ブロック支店名称
        bo.setSitenNm("ブロック1");
        // 県域支店Cd
        bo.setEigyoCd(1);
        // 県域支店名称
        bo.setEigyoNm("県域支店1");
        // サービスセンタCD
        bo.setScCd(1);
        // サービスセンタ名称
        bo.setScNm("サービスセンタ名称");
        // ビルID
        bo.setBillId(bilSoti[comboBilSoti.getSelectedIndex()][0]);
        // ビル名称
        bo.setBillNm(bilSoti[comboBilSoti.getSelectedIndex()][0]);
        // ビル読み仮名
        bo.setBillKnm("ビル読み仮名1");
        // ビルランクCD
        bo.setBlrankCd(0);
        // ビルランク記号
        bo.setBillRk("◎");
        // 監視資産管理会社CD
        bo.setKSisnkaiCd(1);
        // 監視資産管理会社名称
        bo.setKSisnkaiNm("監視資産管理会社名称1");
        // 特定作業中フラグ
        bo.setTokuteiOnFlg(0);
        //★★★★★ビル特異情報FLG★★★★★★★★
        bo.setBilTokuInfoFlg
        (billTokuiMark.isSelected() ? TokuiFlgConstants.FLG_ON : TokuiFlgConstants.FLG_OFF);
        // 詳細情報格納リスト
        bo.setDetailList(create非同期発生警報個別());

        return bo;
    }
    /**
     * <p>[概 要] 非同期発生警報、警報個別オブジェクトを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報個別オブジェクトリスト
     */
    private List create非同期発生警報個別() {
        List list = new ArrayList();
        AlarmDetailBO bo;

        //件数が空の場合、１件扱い(即終了でもいいけど)
        int numKeiho = 1;
        if (!keihoCount.getText().equals("")) {
            numKeiho = Integer.parseInt(keihoCount.getText());
        }

        //警報数分ループ
        for (int i = 0; i < numKeiho; i++) {

            long count発生復旧時刻 = 0L;

            bo = new AlarmDetailBO();

            if (btnHehu1.isSelected()) {
                // 発生警報ID
                bo.setGenId(count発生警報ID);
                // 発生･復旧フラグ
                bo.setHeHuFlg(HeHuFlgConstants.GENERATING);
            } else if (btnHehu2.isSelected()) {
                // 復旧警報ID
                bo.setGenId(count復旧警報ID);
                bo.setRecvId(count復旧警報ID);
                // 発生･復旧フラグ
                bo.setHeHuFlg(HeHuFlgConstants.RESTORATION);
            }
            // 警報発生･復旧日時
            count発生復旧時刻 = System.currentTimeMillis();
            bo.setKhafuDt(new Timestamp(count発生復旧時刻));
            // M系･簡易RE識別フラグ
            bo.setMbFlg(button1.isSelected() ? MbFlgConstants.M : MbFlgConstants.BKUPRE);
            // 警報確認フラグ
            bo.setKeihoKakuninFlg(button3.isSelected()
                ? KeihoKakuninFlgConstants.FLAG_ON : KeihoKakuninFlgConstants.FLAG_OFF);
            // 配信対象区分
            bo.setMikakuFlg(NullValueConstants.INT_NULL);
            // 監視装置ID
            bo.setSotiId("91000000" + count装置ID);
            // 監視装置名称(共有)
            bo.setSotNm1("監視装置名称(共有)‐" + count発生警報ID);
            // 監視装置名称(個別)
            bo.setSotNm2(bilSoti[comboBilSoti.getSelectedIndex()][1] + count発生警報ID);
            // 監視設備資産管理会社CD
            bo.setSSisnkaiCd(1);
            // 監視設備資産管理会社名称
            bo.setSSisnkaiNm("監視設備資産管理会社名称" + count発生警報ID);
            // 資産管理事業所CD
            bo.setSisnjgshCd(1);
            // 資産管理事業所名称
            bo.setSisnjgshNm("資産管理事業所名称");
            // 機器品名CD
            bo.setKikiCd(1);
            // RE試験中フラグ
            bo.setResikenFlg(ReSikenFlgConstants.FLAG_OFF);
            // 設置フロアCD
            bo.setFloorCd(1);
            // 設置フロア名称
            bo.setFloorNm("設置" + count発生警報ID);
            // 設備I/F種別
            bo.setSotiIfCd(2);
            // 号器
            bo.setGoki(1);
            // ユニット台数
            bo.setUnitSu(0);
            // 警報日時識別
            bo.setKeihodtSbt(KeihoDtSbtFlgConstants.INIT_INFO); //CHG_INFO
            // 警報識別CD
            bo.setKeihoSibtCd(8);
            // 警報識別詳細CD
            bo.setKeihoSistCd(9);
            // 警報種別CD
            if (combo.getSelectedItem().equals("ＳＭＪ")) {
                bo.setKeihousbtCd(KeihouSbtCdConstants.SMJ);
            } else if (combo.getSelectedItem().equals("ＭＪ")) {
                bo.setKeihousbtCd(KeihouSbtCdConstants.MJ);
            } else if (combo.getSelectedItem().equals("ＭＮ")) {
                bo.setKeihousbtCd(KeihouSbtCdConstants.MN);
            } else if (combo.getSelectedItem().equals("ＳＴ")) {
                bo.setKeihousbtCd(KeihouSbtCdConstants.ST);
            } else if (combo.getSelectedItem().equals("通信異常")) {
                bo.setKeihousbtCd(KeihouSbtCdConstants.COMM_TROUBLE);
            }

            // 警報種別名称
            bo.setKeihousbtNm(combo.getSelectedItem().toString() + "[" + count発生警報ID + "]");
            // 共有フラグ
            bo.setKyoyuFlg(KyoyuFlgConstants.NONE);
            // 警報内容CD
            bo.setKeihouCd(count警報内容CD);
            // 警報内容名称
            bo.setKeihouNm("警報内容名称" + "[" + count発生警報ID + "]");

            // 対応分類CD
            if (comboTaiouBunrui.getSelectedIndex() == 0) {
                bo.setTaioubunruiCd(NullValueConstants.INT_NULL);
            } else {
                bo.setTaioubunruiCd(comboTaiouBunrui.getSelectedIndex());
            }
            // 対応分類名称
            if (comboTaiouBunrui.getSelectedIndex() == 0) {
                bo.setTaioubunruiNm("");
            } else {
                bo.setTaioubunruiNm(comboTaiouBunrui.getSelectedItem().toString());
            }
            // 対応中フラグ
            bo.setTaiocyuFlg(taiouExist.isSelected() ? TaiocyuFlgConstants.FLG_SUPPORT : TaiocyuFlgConstants.FLG_BEFORE);
            // 装置試験中フラグ
            bo.setSikenFlg(SikenFlgConstants.FLAG_OFF);
            // 新設中試験モードフラグ
            bo.setSinsetuFlg(SinsetuFlgConstants.FLAG_OFF);
            // 警報マスク中フラグ
            bo.setKeihoMskcFlg(keihoMask.isSelected() ? KeihoMskcFlgConstants.MASK : KeihoMskcFlgConstants.NOMAL);
            // 停電マスク中フラグ
            bo.setTidenmskcFlg(teidenMask.isSelected() ? TidenMskcFlgConstants.FLG_MASK : TidenMskcFlgConstants.FLG_GENERAL);
            // 遠隔試験中フラグ
            bo.setEnsikenFlg(EnsikenFlgConstants.FLG_NON_TEST);
            // 通信異常マスク中フラグ
            bo.setTushincFlg(TushinCFlgConstants.NORMAL);
            // 放電マスク中フラグ
            bo.setHoudenFlg(HoudenFlgConstants.GENERAL);
            // B系マスク中フラグ
            bo.setBkeiFlg(BkeiFlgConstants.FLG_GENERAL);
            // 業拡用組織フラグ
            bo.setGykFlg(GykFlgConstants.FLAG_OFF);
            // 地気端子種別CD
            bo.setTikitansisbtCd(TikiTansiSbtCdConstants.GENERAL);
//            // 警報計測値グループID
            bo.setKeisokuGid(1);
//            // 警報計測値格納リスト
            bo.setMeasList(create非同期発生計測値情報());
//            // 時間しきい値格納リスト
            bo.setTimeThresholdList(create非同期発生時間しきい値情報());
//            // 多発警報マスク中フラグ
            bo.setManyMaskFlg(manyAlarmMask.isSelected() ? ManyMaskFlgConstants.MANY_MASK : ManyMaskFlgConstants.NOT_MANY_MASK);
//            // 診断グループ識別
            bo.setShindanG("診断" + count発生警報ID);
//            // 抑止解除種別CD
            bo.setYokukaisbtCd(YokukaiSbtCdConstants.NON_SETUP);

            if (btnStateChange1.isSelected()) {
                bo.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
            } else if (btnStateChange2.isSelected()) {
                bo.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
            } else {
                bo.setMTroublecFlg(2);
            }
            //★★★★★装置、警報特異情報FLG★★★★★★★★
            bo.setSotiTokuInfoFlg
            (sotiTokuiMark.isSelected() ? TokuiFlgConstants.FLG_ON : TokuiFlgConstants.FLG_OFF);
            bo.setKeihoTokuInfoFlg
            (keihoTokuiMark.isSelected() ? TokuiFlgConstants.FLG_ON : TokuiFlgConstants.FLG_OFF);


            // リストに格納
            list.add(bo);
            //count警報内容CD++;
            if (btnHehu1.isSelected()) {
                // 発生警報ID
                count発生警報ID++;
            }else if (btnHehu2.isSelected()) {
                count復旧警報ID++;
            }
            count装置ID++;

        }
        return list;
    }
    /**
     * <p>[概 要] 非同期発生計測値情報を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return
     */
    private List create非同期発生計測値情報() {
        List list = new ArrayList();

        AlarmMeasBO bo = new AlarmMeasBO();
        // 警報計測値履歴ID
        bo.setKeisokuRid(1);
        // 計測内容CD
        bo.setKeisokuCd(86);
        // 計測内容名称
        bo.setKeisokuNm("蓄電池温度");
        // 計測端子種別CD
        bo.setKeisokutansisbtCd(KeisokuTansiSbtCdConstants.GENERAL);
        // 計測単位CD
        bo.setKeisokutaniCd(14);
        // 計測単位名称
        bo.setKeisokutaniNm("℃");
        // 極性
        bo.setKyokusei(" ");
        // 計測値
        bo.setKeisoku(new BigDecimal("39.98"));
        // 計測値エラーコード
        bo.setKeisokuErrCd(KeisokuErrCdConstants.NORMAL);
        // 設定値識別CD
        bo.setSetteisbtCd(SetteisbtCdConstants.NONE);
        // 設定値識別名称
        bo.setSetteisbtNm("（値無し）");
        // しきい値設定値
//        bo.setSikiValue(new BigDecimal("0.00"));
        // リストに追加
        list.add(bo);

        bo = new AlarmMeasBO();
        // 警報計測値履歴ID
        bo.setKeisokuRid(2);
        // 計測内容CD
        bo.setKeisokuCd(32);
        // 計測内容名称
        bo.setKeisokuNm("蓄電池電圧");
        // 計測端子種別CD
        bo.setKeisokutansisbtCd(KeisokuTansiSbtCdConstants.GENERAL);
        // 計測単位CD
        bo.setKeisokutaniCd(2);
        // 計測単位名称
        bo.setKeisokutaniNm("V");
        // 極性
        bo.setKyokusei("-");
        // 計測値
        bo.setKeisoku(new BigDecimal("38.987"));
        // 計測値エラーコード
        bo.setKeisokuErrCd(KeisokuErrCdConstants.NORMAL);
        // 設定値識別CD
        bo.setSetteisbtCd(SetteisbtCdConstants.NONE);
        // 設定値識別名称
        bo.setSetteisbtNm("（値無し）");
        // しきい値設定値
//        bo.setSikiValue(new BigDecimal("0.00"));
        // リストに追加
        list.add(bo);

        return list;
    }
    /**
     * <p>[概 要] 非同期復旧時間しきい値情報を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return
     */
    private List create非同期発生時間しきい値情報() {
        List list = new ArrayList();

        AlarmTimeThresholdBO bo = new AlarmTimeThresholdBO();
        // 警報ID
        bo.setKeihoId(1);
        // 設定値識別CD1
        bo.setSetteisbtCd1(SetteisbtCdConstants.SET_1);
        // 時間しきい値1設定値
        bo.setTm1Value(1);
        // 設定値識別CD2
        bo.setTm2Value(SetteisbtCdConstants.SET_2);
        // 時間しきい値2設定値
        bo.setTm2Value(0);
        // リストに追加
        list.add(bo);

        return list;
    }
    
    private BaseButton getBtnSendStateChange() {
        if (btnSendStateChange == null) {
            btnSendStateChange = new BaseButton("非同期状態変化警報送信");
            btnSendStateChange.setBounds(15, 190, 200, 25);
            btnSendStateChange.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    System.gc();
                        MonitorInfoManageCsMessageDispatcher.getInstance().dispatch(
                                create非同期状態変化警報());
                } catch (Exception ex) {
                    ex.printStackTrace();
                } finally {
                }
            }
        });
        }
        return btnSendStateChange;
    }

    /**
     * <p>[概 要] 非同期状態変化警報を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 非同期状態変化警報
     */
    private AlarmBO create非同期状態変化警報() {
        AlarmBO bo = new AlarmBO();

        // 電文ID
        bo.setMessageId(AlarmBO.MESSAGE_ID);
        // 電文種別設定
        bo.setMessageKind(2);
        // ブロック支店CD
        bo.setSitenCd(1);
        // ブロック支店名称
        bo.setSitenNm("ブロック1");
        // 県域支店Cd
        bo.setEigyoCd(1);
        // 県域支店名称
        bo.setEigyoNm("県域支店1");
        // サービスセンタCD
        bo.setScCd(1);
        // サービスセンタ名称
        bo.setScNm("サービスセンタ名称");
        // ビルID
        bo.setBillId(bilSoti[comboBilSoti.getSelectedIndex()][0]);
        // ビル名称
        bo.setBillNm(bilSoti[comboBilSoti.getSelectedIndex()][0]);
        // ビル読み仮名
        bo.setBillKnm("ビル読み仮名1");
        // ビルランクCD
        bo.setBlrankCd(0);
        // ビルランク記号
        bo.setBillRk("◎");
        // 監視資産管理会社CD
        bo.setKSisnkaiCd(1);
        // 監視資産管理会社名称
        bo.setKSisnkaiNm("監視資産管理会社名称1");
        // 特定作業中フラグ
        bo.setTokuteiOnFlg(0);
        //★★★★★ビル特異情報FLG★★★★★★★★
        //bo.setBilTokuInfoFlg(1);
        // 詳細情報格納リスト
        bo.setDetailList(create非同期状態変化個別());

        return bo;
    }

    /**
     * <p>[概 要] 非同期状態変化個別オブジェクトを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 非同期状態変化個別
     */
    private List create非同期状態変化個別() {
        List list = new ArrayList();
        StatChgBO bo;

        bo = new StatChgBO();

        if (btnHehu1.isSelected()) {
            // 発生警報ID
            bo.setGenId(Long.parseLong(stateChangeKeihouId.getText()));
            // 発生･復旧フラグ
            bo.setHeHuFlg(HeHuFlgConstants.GENERATING);
        } else if (btnHehu2.isSelected()) {
            // 発生警報ID
            bo.setGenId(Long.parseLong(stateChangeKeihouId.getText()));
            // 復旧警報ID
            bo.setRecvId(Long.parseLong(stateChangeKeihouId.getText()));
            // 発生･復旧フラグ
            bo.setHeHuFlg(HeHuFlgConstants.RESTORATION);
        }
        
        // 監視装置ID
        bo.setSotiId(bilSoti[comboBilSoti.getSelectedIndex()][1]);
//        // 監視設備資産管理会社CD
//        bo.setSSisnkaiCd(1);
//        // RE試験中フラグ
//        bo.setResikenFlg(ReSikenFlgConstants.FLAG_ON);
//        // 装置試験中フラグ
//        bo.setSikenFlg(1);
//        // 新設中試験モードフラグ
//        bo.setSinsetuFlg(1);
//        // 警報マスク中フラグ
        bo.setKeihoMskcFlg(keihoMask.isSelected() ? KeihoMskcFlgConstants.MASK : KeihoMskcFlgConstants.NOMAL);
//        // 警報マスク設定フラグ
//        bo.setKeihoMskSetupFlg(KeihoMskSetupFlgConstants.CANCEL);
//        // 停電マスク中フラグ
        bo.setTidenmskcFlg(teidenMask.isSelected() ? TidenMskcFlgConstants.FLG_MASK : TidenMskcFlgConstants.FLG_GENERAL);
//        // 放電マスク中フラグ
//        bo.setHoudenFlg(HoudenFlgConstants.GENERAL);
//        // 遠隔試験中フラグ
//        bo.setEnsikenFlg(EnsikenFlgConstants.FLG_NON_TEST);
//        // M系異常中フラグ
        
        if (btnStateChange1.isSelected()) {
            bo.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
        } else if (btnStateChange2.isSelected()) {
            bo.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
        } else {
            bo.setMTroublecFlg(2);
        }
         
//        // 通信異常マスク中フラグ
//        bo.setTushincFlg(TushinCFlgConstants.NORMAL);
//        // 業拡用組織フラグ
//        bo.setGykFlg(GykFlgConstants.FLAG_OFF);
//        // 診断グループ識別
//        bo.setShindanG("診断");
//        // 抑止解除種別CD
//        bo.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);
//        // 確認決定日時
//        bo.setYokukaiMDt(new Timestamp(10000000));
        // 警報識別CD
        bo.setKeihoSibtCd(8);
        // 警報識別詳細CD
        bo.setKeihoSistCd(9);
        // 警報種別CD
        if (combo.getSelectedItem().equals("ＳＭＪ")){
            bo.setKeihousbtCd(KeihouSbtCdConstants.SMJ);
        }else if (combo.getSelectedItem().equals("ＭＪ")){
            bo.setKeihousbtCd(KeihouSbtCdConstants.MJ);
        }else if (combo.getSelectedItem().equals("ＭＮ")){
            bo.setKeihousbtCd(KeihouSbtCdConstants.MN);
        }else if (combo.getSelectedItem().equals("ＳＴ")){
            bo.setKeihousbtCd(KeihouSbtCdConstants.ST);
        }else if (combo.getSelectedItem().equals("通信異常")){
            bo.setKeihousbtCd(KeihouSbtCdConstants.COMM_TROUBLE);
        }
        // 警報内容CD
        bo.setKeihouCd(10);
        // 地気端子種別CD
        bo.setTikitansisbtCd(TikiTansiSbtCdConstants.GENERAL);
//        // 多発警報マスク中フラグ
//        bo.setManyMaskFlg(ManyMaskFlgConstants.NOT_MANY_MASK);
        // リストに追加
        list.add(bo);

        return list;
    }

    /**
     * <p>
     * [概 要] ダイアログのボタン押下結果を受けます。
     * </p>
     * <p>
     * [詳 細] 何もしません。
     * </p>
     * <p>
     * [備 考] 特にありません。
     * </p>
     * 
     * @param answer
     *            ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {

    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        //******* リスナーを削除 *******//
        // サンプルの監視業務ディスパッチャーからCS間メッセージのリスナーを削除
        //AccomInfoDetailCLMonitoringCsMessageDispatcher.getInstance().removeCsMessageListener(this);
        //*****************************************//
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private JPanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.setSize(263, 370);
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 非同期ビル停電管理電文を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 非同期発生警報電文
     */
    private PowerfailBO createビル停電管理電文() {
        PowerfailBO bo = new PowerfailBO();

        // 電文ID
        bo.setMessageId(AlarmBO.MESSAGE_ID);
        // 電文種別設定
        bo.setMessageKind(11);
        // ブロック支店CD
        bo.setSitenCd(1);
        // ブロック支店名称
        bo.setSitenNm("ブロック1");
        // 県域支店Cd
        bo.setEigyoCd(1);
        // 県域支店名称
        bo.setEigyoNm("県域支店1");
        // サービスセンタCD
        bo.setScCd(1);
        // サービスセンタ名称
        bo.setScNm("サービスセンタ名称");
        // ビルID
        if ("Ａビル".equals(bilSoti[comboBilSoti.getSelectedIndex()][0])) {
            bo.setBillId("9A6FF351822011D3AA8B006008CB1941");
        } else if ("Ｂビル".equals(bilSoti[comboBilSoti.getSelectedIndex()][0])) {
            bo.setBillId("9A6FF351822011D3AA8B006008CB1942");
        } else {
            bo.setBillId("9A6FF351822011D3AA8B006008CB1943");
        }
        // ビル名称
        bo.setBillNm(bilSoti[comboBilSoti.getSelectedIndex()][0]);
        // ビル読み仮名
        bo.setBillKnm("ビル読み仮名1");
        // ビルランクCD
        bo.setBlrankCd(0);
        // ビルランク記号
        bo.setBillRk("◎");
        // 監視資産管理会社CD
        bo.setKSisnkaiCd(1);
        // 監視資産管理会社名称
        bo.setKSisnkaiNm("監視資産管理会社名称1");
        // 特定作業中フラグ
        bo.setTokuteiOnFlg(0);
        //受電形態
        bo.setReceivedType(1);
        bo.setReceivedTypeNm("商用");

        // 詳細情報格納リスト
        bo.setDetailList(create非同期ビル停電管理個別());
        return bo;
    }
    /**
     * <p>[概 要] 非同期ビル停電管理、警報個別オブジェクトを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報個別オブジェクトリスト
     */
    private List create非同期ビル停電管理個別() {

        List list = new ArrayList();

        long count発生復旧時刻 = 0L;
        if (keihoListSecond.isSelected()) {
	        count発生復旧時刻 = System.currentTimeMillis();
            PowerfailDetailBO bo2;
            bo2 = new PowerfailDetailBO();

            bo2.setKansiId("910000002081");     // 監視装置ID
            bo2.setFirstGenId(count発生警報ID);     // 初回発生警報ID
            bo2.setFirstGenDate
            (new Timestamp(count発生復旧時刻));     // 初回発生日時
            bo2.setFirstGenDateFlg(1); // 初回発生日時識別
            bo2.setFirstGenFlg(1);     // 初回発生確認フラグ

            //bo.setFirstRestId
            //(count発生警報ID);     // 初回復旧警報ID
            //bo.setFirstRestFlg();     // 初回復旧確認フラグ


            if (btnHehu1.isSelected()) {
                bo2.setLatestGenId(count発生警報ID);     // 最新発生警報ID
                bo2.setLatestGenDate
                (new Timestamp(count発生復旧時刻));     // 最新発生日時
                bo2.setLatestGenDateFlg(1);     // 最新発生日時識別
                bo2.setLatestGenFlg(0);         // 最新発生確認フラグ
                //bo2.setHeHuFlg(HeHuFlgConstants.GENERATING);
            } else if (btnHehu2.isSelected()) {
                // 復旧警報ID
                bo2.setLatestRestId(1000);
                bo2.setLatestRestDate
                (new Timestamp(count発生復旧時刻));     // 最新発生日時
                bo2.setFirstRestFlg(0);     // 初回復旧確認フラグ
                // 発生･復旧フラグ
                //bo.setHeHuFlg(HeHuFlgConstants.RESTORATION);
            }
            //bo2.setLatestRestId
            //(count発生警報ID);     // 最新復旧警報ID
            //bo2.setLatestRestDate
            //(new Timestamp(count発生復旧時刻));     // 最新復旧日時

            //bo.setLatestRestDateFlg(1);     // 最新復旧日時識別
            bo2.setLatestRestFlg(0);     // 最新復旧確認フラグ
            bo2.setTeidenNum(3);     // 停電回数
            bo2.setTotalSec(5);     // 累積経過秒
            bo2.setTotalDtSbt(2);     // 累積日時識別
            bo2.setKeihoSibtCd(2);     // 警報識別ＣＤ
            bo2.setTaioubunruiCd(7);     // 対応分類ＣＤ
            bo2.setTaioubunruiNm("分類1");     // 対応分類名称

            if (btnStateChange1.isSelected()) {     // Ｍ系異常
                bo2.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
            } else if (btnStateChange2.isSelected()) {
                bo2.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
            } else {
                bo2.setMTroublecFlg(2);
            }

            bo2.setHanteiHeHuFlg(0);   // 発生復旧フラグ
            bo2.setFloorCd(2);         // 設置フロアＣＤ
            bo2.setSisnkaiSoCd(1);     // 装置資産管理会社ＣＤ
            bo2.setSisnkaiOfficeCd(2); // 装置資産管理事業所ＣＤ
            bo2.setSotiIfCd(1);     // 設備Ｉ／Ｆ種別
            bo2.setGyksotiFlg(1);   // 業拡装置フラグ
            bo2.setTokuInfoFlg      // 停電ビル特異情報有無フラグ
            (powerFailTokuiMark.isSelected() ? TokuiFlgConstants.FLG_OFF : TokuiFlgConstants.FLG_ON);
            count警報内容CD++;
            count発生警報ID++;
            count装置ID++;
            list.add(bo2);
        }


        PowerfailDetailBO bo;
        for (int i = 0; i < 1; i++) {

            bo = new PowerfailDetailBO();
            count発生復旧時刻 = System.currentTimeMillis();

            bo.setKansiId("910000002081");     // 監視装置ID
            if (btnHehu1.isSelected()) {
                bo.setLatestGenId(count発生警報ID);     // 最新発生警報ID
                bo.setLatestGenDate
                (new Timestamp(count発生復旧時刻));     // 最新発生日時
                bo.setLatestGenDateFlg(1);     // 最新発生日時識別
                bo.setLatestGenFlg(0);         // 最新発生確認フラグ
                //bo2.setHeHuFlg(HeHuFlgConstants.GENERATING);
            } else if (btnHehu2.isSelected()) {
                // 復旧警報ID
                bo.setLatestRestId(1000);
                bo.setLatestRestDate
                (new Timestamp(count発生復旧時刻));     // 最新発生日時
                bo.setFirstRestFlg(0);     // 初回復旧確認フラグ
                // 発生･復旧フラグ
                //bo.setHeHuFlg(HeHuFlgConstants.RESTORATION);
            }
            bo.setLatestGenId(count発生警報ID);     // 最新発生警報ID
            bo.setLatestGenDate
            (new Timestamp(count発生復旧時刻));     // 最新発生日時
            bo.setLatestGenDateFlg(1);     // 最新発生日時識別
            bo.setLatestGenFlg(0);         // 最新発生確認フラグ

            //bo.setLatestRestId
            //(count発生警報ID);     // 最新復旧警報ID
            //bo.setLatestRestDate
            //(new Timestamp(count発生復旧時刻));     // 最新復旧日時

            //bo.setLatestRestDateFlg(1);     // 最新復旧日時識別
            bo.setLatestRestFlg(0);     // 最新復旧確認フラグ
            bo.setTeidenNum(3);     // 停電回数
            bo.setTotalSec(5);     // 累積経過秒
            bo.setTotalDtSbt(2);     // 累積日時識別
            bo.setKeihoSibtCd(2);     // 警報識別ＣＤ
            bo.setTaioubunruiCd(7);     // 対応分類ＣＤ
            bo.setTaioubunruiNm("分類2");     // 対応分類名称

            if (btnStateChange1.isSelected()) {     // Ｍ系異常
                bo.setMTroublecFlg(MainDuringTrblFlagConstants.NORMAL);
            } else if (btnStateChange2.isSelected()) {
                bo.setMTroublecFlg(MainDuringTrblFlagConstants.TROUBLE);
            } else {
                bo.setMTroublecFlg(2);
            }

            bo.setHanteiHeHuFlg(0);   // 発生復旧フラグ
            bo.setFloorCd(2);         // 設置フロアＣＤ
            bo.setSisnkaiSoCd(1);     // 装置資産管理会社ＣＤ
            bo.setSisnkaiOfficeCd(2); // 装置資産管理事業所ＣＤ
            bo.setSotiIfCd(1);     // 設備Ｉ／Ｆ種別
            bo.setGyksotiFlg(1);   // 業拡装置フラグ
            bo.setTokuInfoFlg      // 停電ビル特異情報有無フラグ
            (powerFailTokuiMark.isSelected() ? TokuiFlgConstants.FLG_ON : TokuiFlgConstants.FLG_OFF);

            // リストに格納
            list.add(bo);

            count警報内容CD++;
            count発生警報ID++;
            //count装置ID++;

        }
        return list;
    }
}


/*
 * $Log$
 */