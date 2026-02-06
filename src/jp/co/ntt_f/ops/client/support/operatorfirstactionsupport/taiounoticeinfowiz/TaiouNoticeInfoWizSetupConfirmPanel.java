package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Calendar;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.LineBorder;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseScrollPane;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.ExcelHelper;
import jp.co.ntt_f.ops.client.base.util.ExcelHelperException;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizPanel;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.common.AbstractWizardFrame;
import jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.taiounoticeinfowiz.base.AbstractTaiouNoticeInfoWizCL;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;

/**
 * <p>[概 要] 設定確認画面のパネルです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/03 v3_2-35 新規</p>
 * <p>[履 歴] 2008/03/25 CW32-0394 SI修正</p>
 * <p>[履 歴] 2008/03/27 CW32-0410 SI修正</p>
 * <p>[履 歴] 2008/04/15 CW32-0475 SI修正</p>
 * <p>[履 歴] 2008/04/18 CW32-0484 SI修正</p>
 * <p>[履 歴] 2008/04/25 CW32-0487 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/03 尹 星晋 初版
 * @author 2008/03/25 尹 星晋 CW32-0394 SI修正
 * @author 2008/03/27 尹 星晋 CW32-0410 SI修正
 * @author 2008/04/15 胡 佳平 CW32-0475 SI修正
 * @author 2008/04/18 胡 佳平 CW32-0484 SI修正
 * @author 2008/04/25 胡 佳平 CW32-0487 SI修正
 */
public class TaiouNoticeInfoWizSetupConfirmPanel extends AbstractWizPanel {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizSetupConfirmPanel.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 機能IDに画面IDを設定します。
     */
    static final String FUNCTION_ID = "M020109";
    /**
     * 画面名称です。
     */
    static final String FUNCTION_NAME = "設定確認";
    /**
     * 確認内容のScrollPaneです。
     */
    private JScrollPane jspKakuninnnayou = null;
    /**
     * 確認内容のテキストアリアです。
     */
    private JTextArea kakuninnnayouTextArea = null;
    /**
     * 展開して確認のボタンです。
     */
    private BaseButton finalCheckButton = null;
    /**
     * 対応分類・ラーム名です。
     */
    private BaseLabel confirmNm = null;
    /**
     * ファイル出力に失敗した際に使用するメッセージ ID です。
     */
    private static final String ID_OUTPUT_ERROR = "CZ00112";
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 最大化不可で、最小化を指定します。</p>
     * <p>[備 考] 対応業務専用のコンストラクタです。</p>
     * @param newWizCL 対応分類・アラーム作成ウィザード画面
     */
    public TaiouNoticeInfoWizSetupConfirmPanel(AbstractTaiouNoticeInfoWizCL newWizCL) {
       super(newWizCL);
       initPanel();
    }
    /**
     * <p>[概 要] 画面実装を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void initPanel() {
       this.setBounds(200, 40, 817, 370);
       this.setLayout(null);
       this.add(getConfirmNm(), null);
       this.add(getJspKakuninnnayou(), null);
       this.add(getFinalCheckButton(), null);
    }
    /**
    * <p>[概 要] 確認ボタンを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return 展開して確認のボタン
    */
    private BaseButton getFinalCheckButton() {
       if (finalCheckButton == null) {
          finalCheckButton = new BaseButton();
          finalCheckButton.setBounds(500, 10, 110, 25);
          finalCheckButton.setText("展開して確認");
          finalCheckButton.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                requestResult();
             }
          });
       }
       return finalCheckButton;
    }
    /**
    * <p>[概 要] 対応分類・アラーム名の内容を返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return confirmkanishikichimei 対応分類・アラーム名
    */
    private BaseLabel getConfirmNm() {
       if (confirmNm == null) {
          confirmNm = new BaseLabel();
          confirmNm.setBounds(10, 10, 500, 20);
          //アラーム/対応分類
          if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_ADD
                || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {

              if (getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm() != null
                    && getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm().length() > 0) {

                getConfirmNm().setText("対応分類：" + getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm() + "を次の条件で設定します。");

             }
          } else {
             if (getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm() != null
                    && getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm().length() > 0) {

                getConfirmNm().setText("アラーム：" + getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm() + "を次の条件で設定します。");

             }
          }
       }
       return confirmNm;
    }
   /**
    * <p>[概 要] 確認内容のScrollPaneのラベルを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return BaseLabel　確認内容のScrollPane;
    */
    private JScrollPane getJspKakuninnnayou() {
       if (jspKakuninnnayou == null) {
          jspKakuninnnayou = new BaseScrollPane();
          jspKakuninnnayou.setBounds(10, 40, 600, 500 - 180);
          jspKakuninnnayou.setViewportView(getKakuninnnayouTextArea());
          jspKakuninnnayou.setBorder(new LineBorder(BaseColorConstants.BACK_WIDGETS));
       }
       return jspKakuninnnayou;
    }
    /**
    * <p>[概 要] 確認内容のテキストアリアのラベルを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return BaseLabel　確認内容のテキストアリア;
    */
    private JTextArea getKakuninnnayouTextArea() {
       if (kakuninnnayouTextArea == null) {
          kakuninnnayouTextArea = new JTextArea();
          kakuninnnayouTextArea.setEditable(false);
          kakuninnnayouTextArea.setBackground(BaseColorConstants.BACK_WIDGETS);
       }
       return kakuninnnayouTextArea;
    }
    /**
    * <p>[概 要] 確認内容のテキストアリアの内容設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void setKakuninnnayou() {

       StringBuffer sb = new StringBuffer();

       //対応分類・アラーム条件名称
       if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_ADD
             || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
          if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm() != null
                && getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm().length() > 0) {
             sb.append("  対応分類条件名  ：" + getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm() + "\n");
          }
       } else {
          if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm() != null
                && getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm().length() > 0) {
             sb.append("  アラーム条件名  ：" + getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm() + "\n");
          }
       }
       //対応分類
       // CW32-0487SI追加開始
       if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
               == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SUPPORT) {
       // CW32-0487SI追加終了
           if (getTaiouSysAlmWizCLBO().getTaioubunruiNmw() != null
                   && getTaiouSysAlmWizCLBO().getTaioubunruiNmw() != null
                   && getTaiouSysAlmWizCLBO().getTaioubunruiNmw().length() > 0) {
              sb.append("  対応分類        ：" + getTaiouSysAlmWizCLBO().getTaioubunruiNmw() + "\n");
           }
       // CW32-0487SI追加開始
       }
       // CW32-0487SI追加終了
       //設備資産管理会社
       if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
               == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON
               || getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                       == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
           if (getTaiouSysAlmWizCLBO().getSisnkaiSotNm() != null
                   && getTaiouSysAlmWizCLBO().getSisnkaiSotNm().length() > 0) {
              sb.append("  設備資産管理会社：" + getTaiouSysAlmWizCLBO().getSisnkaiSotNm() + "\n");
           } else {
              sb.append("  設備資産管理会社：" + "特定しない" + "\n");
           }
       }
       //ビル資産管理会社
       if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
               == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {

           if (getTaiouSysAlmWizCLBO().getSisnkaiBillNm() != null
                   && getTaiouSysAlmWizCLBO().getSisnkaiBillNm().length() > 0) {
              sb.append("  ビル資産管理会社：" + getTaiouSysAlmWizCLBO().getSisnkaiBillNm() + "\n");
           } else {
              sb.append("  ビル資産管理会社：" + "特定しない" + "\n");
           }
       }

       if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn() == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL
               || getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                       == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI) {
           //県域
           if (getTaiouSysAlmWizCLBO().getEigyoNm() != null
                   && getTaiouSysAlmWizCLBO().getEigyoNm().length() > 0) {
              sb.append("  県域            ：" + getTaiouSysAlmWizCLBO().getEigyoNm() + "\n");
           }
           // サービスセンタ
           if (getTaiouSysAlmWizCLBO().getScNm() != null
                   && getTaiouSysAlmWizCLBO().getScNm().length() > 0) {
              sb.append("  サービスセンタ  ：" + getTaiouSysAlmWizCLBO().getScNm() + "\n");
           }
           // ビル
           if (getTaiouSysAlmWizCLBO().getBillNm() != null
                   && getTaiouSysAlmWizCLBO().getBillNm().length() > 0) {
              sb.append("  ビル            ：" + getTaiouSysAlmWizCLBO().getBillNm() + "\n");
           }
       }

       if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
               == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON
               || getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                       == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL) {
           // 設備群
           if (getTaiouSysAlmWizCLBO().getSotignNm() != null
                   && getTaiouSysAlmWizCLBO().getSotignNm().length() > 0) {
              sb.append("  設備群          ：" + getTaiouSysAlmWizCLBO().getSotignNm() + "\n");
           } else {
              sb.append("  設備群          ：" + "特定しない" + "\n");
           }
           // 設備種別群
           if (getTaiouSysAlmWizCLBO().getSotisbtNm() != null
                   && getTaiouSysAlmWizCLBO().getSotisbtNm().length() > 0) {
              sb.append("  設備種別群      ：" + getTaiouSysAlmWizCLBO().getSotisbtNm() + "\n");
           } else {
              sb.append("  設備種別群      ：" + "特定しない" + "\n");
           }
       }

       if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
               == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI) {
           // フロア
           if (getTaiouSysAlmWizCLBO().getFloorNm() != null
                   && getTaiouSysAlmWizCLBO().getFloorNm().length() > 0) {
              sb.append("  フロア          ：" + getTaiouSysAlmWizCLBO().getFloorNm() + "\n");
           }
           // 設備・号器
           if (getTaiouSysAlmWizCLBO().getSotNm() != null
                   && getTaiouSysAlmWizCLBO().getSotNm().length() > 0) {
              sb.append("  設備・号器      ："
                    + getTaiouSysAlmWizCLBO().getSotNm() + " " + getTaiouSysAlmWizCLBO().getGoKi() + "\n");
           }
       }
       // 警報
       if (getTaiouSysAlmWizCLBO().getSetupKeihouList() != null
            && getTaiouSysAlmWizCLBO().getSetupKeihouList().size() > 0
            && getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                    != TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SUPPORT) {

          //警報名称
          String keiho;

          for (int i = 0; i < getTaiouSysAlmWizCLBO().getSetupKeihouList().size(); i++) {

            OpeFstActSptComKeihouNaiyoListBO keihouBO
                        = (OpeFstActSptComKeihouNaiyoListBO) getTaiouSysAlmWizCLBO().getSetupKeihouList().get(i);
            keiho = (keihouBO.getKeihouNm());

            if (i == 0) {
                sb.append("  警報            ：" + keiho + "\n");
            } else {
                sb.append("                    " + keiho + "\n");
            }
          }
       }
       if (sb.toString().length() > 0) {
          getKakuninnnayouTextArea().setText(sb.toString());
       }

       getJspKakuninnnayou().updateUI();
    }
    /**
     * <p>[概 要] 確認内容をリストで設定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return arrList 確認情報リスト
     */
    private ArrayList getConfirmInfo() {

        ArrayList arrList = new ArrayList();

        //対応分類・対応分類条件名
        if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_ADD
              || getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
            if (getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm() != null
                    && getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm().length() > 0) {
                arrList.add("対応分類：" + getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm());
            }
            if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm() != null
                    && getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm().length() > 0) {
                arrList.add("対応分類条件：" + getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm());
            }
        //アラーム・アラーム条件名
        } else {
           if (getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm() != null
                && getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm().length() > 0) {
                arrList.add("アラーム：" + getTaiouSysAlmWizCLBO().getTaioubunruiNmAlmNm());
           }
           if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm() != null
                && getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm().length() > 0) {
                arrList.add("アラーム条件：" + getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm());
           }
        }
        // 設備資産管理会社
        if (getTaiouSysAlmWizCLBO().getSisnkaiSotNm() != null
                && getTaiouSysAlmWizCLBO().getSisnkaiSotNm().length() > 0) {
            arrList.add("設備資産管理会社：" + getTaiouSysAlmWizCLBO().getSisnkaiSotNm());
        } else {
            arrList.add("設備資産管理会社：特定しない");
        }
         // ビル資産管理会社
        if (getTaiouSysAlmWizCLBO().getSisnkaiBillNm() != null
                && getTaiouSysAlmWizCLBO().getSisnkaiBillNm().length() > 0) {
            arrList.add("ビル資産管理会社：" + getTaiouSysAlmWizCLBO().getSisnkaiBillNm());
        } else {
            arrList.add("ビル資産管理会社：特定しない");
        }
        // 設備群
        if (getTaiouSysAlmWizCLBO().getSotignNm() != null
                && getTaiouSysAlmWizCLBO().getSotignNm().length() > 0) {
            arrList.add("設備群：" + getTaiouSysAlmWizCLBO().getSotignNm());
        } else {
            arrList.add("設備群：特定しない");
        }
        // 設備種別群
        if (getTaiouSysAlmWizCLBO().getSotisbtNm() != null
                && getTaiouSysAlmWizCLBO().getSotisbtNm().length() > 0) {
            arrList.add("設備種別群：" + getTaiouSysAlmWizCLBO().getSotisbtNm());
        } else {
            arrList.add("設備種別群：特定しない");
        }

        return arrList;
    }
    /**
    * <p>[概 要] フォーカス移動順序を設定します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void setFocusControl() {

       BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

       // 「【展開して確認】ボタン」をフォーカスオーダーの次に設定します。
       order.addOrderComponent(finalCheckButton);
       //「【キャンセル】ボタン」をフォーカスオーダーの次に設定します。
       order.addOrderComponent(wizCL.getCancelButton());
       // 「【戻る】ボタン」をフォーカスオーダーの次に設定します。
       order.addOrderComponent(wizCL.getPreviewButton());
       // 「【次へ】ボタン」をフォーカスオーダーの次に設定します。
       order.addOrderComponent(wizCL.getNextButton());
       // 「【登録】ボタン」をフォーカスオーダーの次に設定します。
       order.addOrderComponent(wizCL.getRegisterButton());

       wizCL.setFocusTraversalPolicy(order);

       //画面初期フォーカス設定
       finalCheckButton.requestFocus();
    }
    /**
    * <p>[概 要] サーバから条件展開確認結果一覧リストを取得します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    private void requestResult() {
       //コンボ・一覧リスト取得要求BO作成
       OpeFstActSptComComboListGetReqBO listGetReqBO = new OpeFstActSptComComboListGetReqBO();
       // 要求種別   ２：一覧リスト取得を設定
       listGetReqBO.setReqSbt(2);
       // コンボリスト種別   NULL：なしを設定
       listGetReqBO.setComboSbt(null);
       // 一覧リスト種別    ７：条件展開確認結果一覧リスト
       int []reqListSbt = new int[1];
       reqListSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_JOKENTENKAI;
       listGetReqBO.setListSbt(reqListSbt);

       //選択ＯＰＣ
       listGetReqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
       listGetReqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
       //対応分類条件管理ID／アラーム設定条件管理ID
       listGetReqBO.getKeyEnData().setRecId(getTaiouSysAlmWizCLBO().getTaioualmBO().getRecId());
       //対応分類条件ID／アラーム設定条件ＩＤ
       listGetReqBO.getKeyEnData().setJokenId(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenId());
       //対応分類条件名称／アラーム設定条件名称
       listGetReqBO.getKeyEnData().setJokenNm(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenNm());
       //対応分類CD／アラームＩＤ
       listGetReqBO.getKeyEnData().setTaioubunruiCdAlmId(
            getTaiouSysAlmWizCLBO().getTaioualmBO().getTaioubunruiCdAlmId());
       //ビル資産管理会社ＣＤ（ウィザード条件設定）
       listGetReqBO.getKeyEnData().setSisnkaiBillCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiBillCdw());
       //装置資産管理会社ＣＤ（ウィザード条件設定）
       listGetReqBO.getKeyEnData().setSisnkaiSotCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiSotCdw());
       //装置群ＣＤ（ウィザード条件設定）
       listGetReqBO.getKeyEnData().setSotignCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotignCdw());
       //装置種別群ＣＤ（ウィザード条件設定）
       listGetReqBO.getKeyEnData().setSotisbtCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotisbtCdw());
       //ビルＩＤ（ウィザード条件設定）
       listGetReqBO.getKeyEnData().setBillIdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw());
       //対応分類ＣＤ（ウィザード条件設定）
       listGetReqBO.getKeyEnData().setTaioubunruiCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getTaioubunruiCdw());
       //レコード更新日時
       listGetReqBO.getKeyEnData().setRecTimestamp(getTaiouSysAlmWizCLBO().getTaioualmBO().getRecTimestamp());
       //レコード更新者
       listGetReqBO.getKeyEnData().setRecUpdateId(getTaiouSysAlmWizCLBO().getTaioualmBO().getRecUpdateId());
       //設定警報内容一覧リスト
       listGetReqBO.setKeihouNaiyoList(getTaiouSysAlmWizCLBO().getSetupKeihouList());
       // DB処理
       listGetReqBO.setMessageId("BM0203");
       sendMessage(listGetReqBO);
    }
    /**
    * <p>[概 要] 画面持ち回データを返します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @return TaiouSysAlmWizCLBO を戻します。
    */
    protected TaiouNoticeInfoWizCLBO getTaiouSysAlmWizCLBO() {
       return ((AbstractTaiouNoticeInfoWizCL)wizCL).getTaiouSysAlmWizCLBO();
    }
    /**
    * <p>[概 要] 「次へ」ボタン押下時、画面処理</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    public void nextBtnActionPerfomced() {
    }
    /**
    * <p>[概 要] 他のパネルから、移動してきた、画面処理です。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    public void dispPanel() {
        //title設定する
        wizCL.getHead1Label().setText("設定条件を確認の上、誤りがなければ登録して下さい");
        wizCL.getHead1Label().setForeground(BaseColorConstants.FORE_WIDGETS);

        //条件区分が共通の場合は展開して確認ボタンを表示
        if (getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn()
                == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON) {
            getFinalCheckButton().setVisible(true);
        } else {
            getFinalCheckButton().setVisible(false);
        }

        //フォーカス移動順序を設定
        setFocusControl();

       //重複チェックを行う
       chkPanel();
       setKakuninnnayou();
    }
    /**
    * <p>[概 要] 「戻る」ボタン押下後、画面処理です。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    */
    public void previewActionPerfomced() {
       getTaiouSysAlmWizCLBO().setBeforejokenKbn(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn());
    }
    /**
    * <p>[概 要] 転移初期表示の場合重複チェックを行うチェックする。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] ボタンを選択可能状態設定する</p>
    */
    protected void chkPanel() {

        //「次へ」設定
        wizCL.disableNextButton();

       //画面持ち回りデータを元にリクエストパラメータの設定を行う。
       TaiouNoticeInfoWizReqBO reqBO = new TaiouNoticeInfoWizReqBO();

       //起動元種別
       reqBO.setStartUpSbt(getTaiouSysAlmWizCLBO().getStartUpSbt());

       //要求種別
       reqBO.setReqSbt(2); //２：重複チェックを設定

       //チェック種別
       reqBO.setChkSbt(NullValueConstants.INT_NULL); // NULLを設定

       //選択ＯＰＣ
       reqBO.setSelectOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
       reqBO.setOpcSbtCd(getTaiouSysAlmWizCLBO().getSelectOpcSbtCd());
       //対応分類条件ID／アラーム設定条件ID
       reqBO.getKeyData().setJokenId(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenId());
       //対応分類CD／アラームＩＤ
       reqBO.getKeyData().setTaioubunruiCdAlmId(getTaiouSysAlmWizCLBO().getTaioualmBO().getTaioubunruiCdAlmId());
       //条件区分
       reqBO.getKeyData().setJokenKbn(getTaiouSysAlmWizCLBO().getTaioualmBO().getJokenKbn());
       //ビル資産管理会社ＣＤ（ウィザード条件設定）
       reqBO.getKeyData().setSisnkaiBillCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiBillCdw());
       //装置資産管理会社ＣＤ（ウィザード条件設定）
       reqBO.getKeyData().setSisnkaiSotCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSisnkaiSotCdw());
       //装置群ＣＤ（ウィザード条件設定）
       reqBO.getKeyData().setSotignCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotignCdw());
       //装置種別群ＣＤ（ウィザード条件設定）
       reqBO.getKeyData().setSotisbtCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotisbtCdw());
       //ビルＩＤ（ウィザード条件設定）
       reqBO.getKeyData().setBillIdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getBillIdw());
       //監視装置ＩＤ（ウィザード条件設定）
       reqBO.getKeyData().setSotiIdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getSotiIdw());
       //対応分類ＣＤ（ウィザード条件設定）
       reqBO.getKeyData().setTaioubunruiCdw(getTaiouSysAlmWizCLBO().getTaioualmBO().getTaioubunruiCdw());
       //設定警報内容一覧リスト
       reqBO.setSetupKeihouList(getTaiouSysAlmWizCLBO().getSetupKeihouList());

       // DB処理
       reqBO.setMessageId("BM0201");
       sendMessage(reqBO);
    }
    /**
     * <p>[概 要] 画面持ち回りデータの条件展開確認結果一覧リストをＥＸＣＥＬ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dbList 条件展開リスト
     */
    private void printExcel(ArrayList dbList) {

        ArrayList dataList = new ArrayList();

        //確認画面の情報
        dataList.add(getConfirmInfo());
        //ＤＢから取る情報
        for (int i = 0; i < dbList.size(); i++) {
            dataList.add(dbList.get(i));
        }
        // 出力日時
        String[] option = new String[] {ClientUtil.SYSTEM_DATE_FORMAT
                .format(Calendar.getInstance().getTime()) };

        try {
            ExcelHelper.execReport(dataList, "jokentenkai_format.xls", FileNameMaker
                    .makeCsvFileName(wizCL.getTitle()), option);
        } catch (ExcelHelperException excelE) {
            // システム異常ログを出力
            writeFatalErroLog(ID_OUTPUT_ERROR, excelE);
        }
    }
    /**
    * <p>[概 要] 端末送信処理です。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newResMessage CS間メッセージ
    */
    protected void sendMessage(AbstractCsMessage newResMessage) {
       wizCL.sendMessage(newResMessage);
    }
    /**
    * <p>[概 要] コンボ・一覧リストを取得します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newResMessage コンボ・一覧リスト取得結果BO
    */
    public void recieveMessage(AbstractCsMessage newResMessage) {

        if (newResMessage instanceof OpeFstActSptComComboListGetResBO) {
            OpeFstActSptComComboListGetResBO listGetResBO = (OpeFstActSptComComboListGetResBO) newResMessage;
            //一覧リスト種別
            int []listSbt = listGetResBO.getListSbt();
            for (int i = 0; i < listSbt.length; i++) {
               // 条件展開リストです。
               if (listSbt[i] == OpeFstActSptComComboListGetReqBO.LISTSBT_JOKENTENKAI) {
                  ArrayList jokenTenkaiList = (ArrayList) listGetResBO.getJokenTenkaiList();
                  printExcel(jokenTenkaiList);
               }
            }
        }
        if (newResMessage instanceof TaiouNoticeInfoWizResBO) {

            TaiouNoticeInfoWizResBO resBO = (TaiouNoticeInfoWizResBO) newResMessage;

            if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROCRESULT_OK) {
                //「登録」ボタンを選択可状態(enable)
                wizCL.enableRegisterButton();
                //「展開して確認」ボタンを選択可状態(enable)
                getFinalCheckButton().setEnabled(true);
            } else if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROCRESULT_REPEATCHKERR) {
                //「展開して確認」ボタンを選択不可状態(disable)
                getFinalCheckButton().setEnabled(false);
                //「登録」ボタンを選択不可状態(disable)
                wizCL.disableRegisterButton();
                //ガイダンスメッセージに以下のメッセージを赤文字で表示する。
                wizCL.getHead1Label().setForeground(ScreenColorConstants.CHAR_ERR_GENYOU);
                // CW32-0484SI修正開始
                // CW32-0410SI修正開始
                // wizCL.getHead1Label().setText("設定された条件で既にアラームが設定されています。");
                // wizCL.getHead1Label().setText("設定された条件で既にアラームが設定されています");
                // 起動元が対応分類の場合
                if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_ADD
                        || getTaiouSysAlmWizCLBO().getStartUpSbt()
                            == TaiouNoticeInfoWizCLBO.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                    wizCL.getHead1Label().setText("設定された条件で既に対応分類が設定されています");
                // 起動元がアラームの場合
                } else {
                    wizCL.getHead1Label().setText("設定された条件で既にアラームが設定されています");
                }
                // CW32-0410SI修正終了
                // CW32-0484SI修正終了
                wizCL.getHead2Label().setForeground(ScreenColorConstants.CHAR_ERR_GENYOU);
                // CW32-0410SI修正開始
                // wizCL.getHead2Label().setText("同条件ではメンテナンス性を向上させる為に設定できません。");
                wizCL.getHead2Label().setText("同条件ではメンテナンス性を向上させる為に設定できません");
                // CW32-0410SI修正終了
            //処理結果存在チェックエラー
            } else if (resBO.getProcResult() == TaiouNoticeInfoWizResBO.PROC_RESULT_EXISTERR) {
                //「展開して確認」ボタンを選択不可状態(disable)
                getFinalCheckButton().setEnabled(false);
                //「登録」ボタンを選択不可状態(disable)
                wizCL.disableRegisterButton();
                //CW32-0475 SI追加開始
                //削除済みエラーでWIZ画面を閉じる
                wizCL.setDialogType(AbstractWizardFrame.DIALOG_PROCRESULT_EXISTERR);
                //CW32-0475 SI追加終了
                //起動元種別が対応分類作成新規（１か２）の場合：メッセージ種別：C、メッセージＩＤ：CM06001
                if (getTaiouSysAlmWizCLBO().getStartUpSbt() == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_ADD
                        || getTaiouSysAlmWizCLBO().getStartUpSbt()
                                == TaiouNoticeInfoWizCP.STARTUPSBT_TAIOUBUNRUI_CHANGE) {
                    BaseDialog dialog = null;
                    //設定したメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                    dialog = BaseDialog.createDialog(wizCL,
                                                     wizCL.getFunctionName(),
                                                     null,
                                                     DialogConstants.BUTTON_KIND_OK,
                                                     DialogConstants.MESSAGE_KIND_WARNING,
                                                     "CM06001");
                    dialog.showDialog();
                //起動元種別がアラーム作成変更（３か４）の場合：メッセージ種別：C、メッセージＩＤ：CM06002
                } else {
                    BaseDialog dialog = null;
                    //設定したメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                    dialog = BaseDialog.createDialog(wizCL,
                                                     wizCL.getFunctionName(),
                                                     null,
                                                     DialogConstants.BUTTON_KIND_OK,
                                                     DialogConstants.MESSAGE_KIND_WARNING,
                                                     "CM06002");
                    dialog.showDialog();
                }

            // 処理結果異常（正常以外）
            } else {
                //「展開して確認」ボタンを選択不可状態(disable)
                 getFinalCheckButton().setEnabled(false);
                //「登録」ボタンを選択不可状態(disable)
                wizCL.disableRegisterButton();
                BaseDialog dialog = null;
                // 返却されたメッセージＩＤをもとに、ダイアログを画面中央にモーダル表示する。
                dialog = wizCL.createDialog(DialogConstants.BUTTON_KIND_OK, resBO);
                dialog.showDialog();

            }
            //CW32-0394SI追加開始
            // 展開して確認ボタンが非活性の場合
            if (!getFinalCheckButton().isEnabled()) {
                // キャンセルボタンにフォーカス設定
                wizCL.getCancelButton().requestFocus();
            }
            //CW32-0394SI追加終了
        }
    }
    // CW32-0475 SI追加開始
    /**
     * <p>[概 要] 設定確認画面のエラー処理。</p>
     * <p>[詳 細] エラー発生時のボタン非活性を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void setConfirmErr() {
        //「展開して確認」ボタンを選択不可状態(disable)
        getFinalCheckButton().setEnabled(false);
        //「登録」ボタンを選択不可状態(disable)
        wizCL.disableRegisterButton();
        //キャンセルボタンにフォーカス設定
        wizCL.getCancelButton().requestFocus();
    }
    // CW32-0475 SI追加終了
    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージ ID
     * @param exception 例外
     */
    private void writeFatalErroLog(String messageId, Exception exception) {

        // システム異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(exception);
        logHelper.writeLog();
    }
}

/*
 * $Log: TaiouNoticeInfoWizSetupConfirmPanel.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */