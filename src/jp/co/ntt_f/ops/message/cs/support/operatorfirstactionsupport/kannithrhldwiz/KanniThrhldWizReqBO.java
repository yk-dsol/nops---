package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 簡易しきい値作成ウィザード要求BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 平山 剛士 初版
 */

public class KanniThrhldWizReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * オペレータ初動サポート一覧（新規）です。
     */
    public static final int STARTUPSBT_OPERATOR_FIRSTACTION_ADD = 1;
    /**
     * オペレータ初動サポート一覧（変更）です。
     */
    public static final int STARTUPSBT_OPERATOR_FIRSTACTION_CHANGE = 2;
    /**
     * 定間隔計測（新規）です。
     */
    public static final int STARTUPSBT_REGINTMEASDISP_ADD = 3;
    /**
     * アラーム通知（再設定）です。
     */
     public static final int STARTUPSBT_ALARM_NOTICE_RESETUP = 4;
    /**
     * 初期表示です。
     */
    public static final int REQSBT_INIT = 1;
    /**
     * 重複です。
     */
    public static final int REQSBT_REPEATCHK = 2;
    /**
     * DB更新です。
     */
    public static final int REQSBT_DBUPD = 3;
    /**
     * 現用チェックです。
     */
    public static final int REQSBT_GENYOCHK = 4;
    /**
     * 計測です。
     */
    public static final int CHKSBT_KEISOKU = 1;
    /**
     * ビルです。
     */
    public static final int CHKSBT_BILL = 2;
    /**
     * 装置です。
     */
    public static final int CHKSBT_SOTI = 3;
    /**
     * 警報です。
     */
    public static final int CHKSBT_KEIHOU = 4;

    /**
     * 起動元種別です。
     */
    private int startUpSbt = NullValueConstants.INT_NULL;
    /**
     * 要求種別です。
     */
    private int reqSbt = NullValueConstants.INT_NULL;
    /**
     * チェック種別です。
     */
    private int chkSbt = NullValueConstants.INT_NULL;
    /**
     * 選択OPCです。
     */
    private int selectOpcSbtCd = NullValueConstants.INT_NULL;
    /**
     * キー情報です。
     */
    private KanniThrhldEnBO keyEnData = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KanniThrhldWizReqBO() {
        super();
        keyEnData = new KanniThrhldEnBO();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public KanniThrhldWizReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        keyEnData = new KanniThrhldEnBO();
    }

    /**
     * <p>[概 要] 起動元種別を返します。</p>
     * <p>[詳 細] 簡易しきい値作成ウィザードの起動元識別（処理区分）</p>
     * <p>[備 考] 1：オペレータ初動サポート一覧画面（新規追加）</p>
     * <p>        2：オペレータ初動サポート一覧画面（変更）</p>
     * <p>        3：定間隔計測画面（新規追加）</p>
     * <p>        4：アラーム通知画面（再設定）</p>
     * @return 起動元種別
     */
    public int getStartUpSbt() {
        return startUpSbt;
    }
    /**
     * <p>[概 要] 起動元種別を設定します。</p>
     * <p>[詳 細] 簡易しきい値作成ウィザードの起動元識別（処理区分）</p>
     * <p>[備 考] 1：オペレータ初動サポート一覧画面（新規追加）</p>
     * <p>        2：オペレータ初動サポート一覧画面（変更）</p>
     * <p>        3：定間隔計測画面（新規追加）</p>
     * <p>        4：アラーム通知画面（再設定）</p>
     * @param newStartUpSbt 起動元種別
     */
    public void setStartUpSbt(int newStartUpSbt) {
        this.startUpSbt = newStartUpSbt;
    }
    /**
     * <p>[概 要] 要求種別を返します。</p>
     * <p>[詳 細] 処理の要求種別</p>
     * <p>[備 考] 1：初期表示</p>
     * <p>        2：重複チェック</p>
     * <p>        3：DB更新要求</p>
     * <p>        4：現用チェック</p>
     * @return 要求種別
     */
    public int getReqSbt() {
        return reqSbt;
    }
    /**
     * <p>[概 要] 要求種別を設定します。</p>
     * <p>[詳 細] 処理の要求種別</p>
     * <p>[備 考] 1：初期表示</p>
     * <p>        2：重複チェック</p>
     * <p>        3：DB更新要求</p>
     * <p>        4：現用チェック</p>
     * @param newReqSbt 要求種別
     */
    public void setReqSbt(int newReqSbt) {
        this.reqSbt = newReqSbt;
    }
    /**
     * <p>[概 要] チェック種別を返します。</p>
     * <p>[詳 細] チェックする種別（要求種別が4：現用チェックの場合に有効）</p>
     * <p>[備 考] 1：計測</p>
     * <p>        2：ビル</p>
     * <p>        3：装置</p>
     * <p>        4：警報</p>
     * @return チェック種別
     */
    public int getChkSbt() {
        return chkSbt;
    }
    /**
     * <p>[概 要] チェック種別を設定します。</p>
     * <p>[詳 細] チェックする種別（要求種別が4：現用チェックの場合に有効）</p>
     * <p>[備 考] 1：計測</p>
     * <p>        2：ビル</p>
     * <p>        3：装置</p>
     * <p>        4：警報</p>
     * @param newChkSbt チェック種別
     */
    public void setChkSbt(int newChkSbt) {
        this.chkSbt = newChkSbt;
    }
    /**
     * <p>[概 要] 選択OPCを返します。</p>
     * <p>[詳 細] 起動元で選択しているOPC識別</p>
     * <p>[備 考] オペレータ初動サポートの場合、画面で選択したOPC定間隔計測の場合、ビルが属するOPC</p>
     * <p>        アラーム通知の場合、アラーム（電文）のOPC</p>
     * @return 選択OPC
     */
    public int getSelectOpcSbtCd() {
        return selectOpcSbtCd;
    }
    /**
     * <p>[概 要] 選択OPCを設定します。</p>
     * <p>[詳 細] 起動元で選択しているOPC識別</p>
     * <p>[備 考] オペレータ初動サポートの場合、画面で選択したOPC定間隔計測の場合、ビルが属するOPC</p>
     * <p>        アラーム通知の場合、アラーム（電文）のOPC</p>
     * @param newSelectOpcSbtCd 選択OPC
     */
    public void setSelectOpcSbtCd(int newSelectOpcSbtCd) {
        this.selectOpcSbtCd = newSelectOpcSbtCd;
    }
    /**
     * <p>[概 要] 参照するキー情報を返します。</p>
     * <p>[詳 細] 要求時のキーとなる項目のみ設定する</p>
     * <p>[備 考] 簡易しきい値EnBO参照</p>
     * @return 参照するキー情報
     */
        public KanniThrhldEnBO getKeyEnData() {
        return keyEnData;
    }
    /**
     * <p>[概 要] 参照するキー情報を設定します。</p>
     * <p>[詳 細] 要求時のキーとなる項目のみ設定する</p>
     * <p>[備 考] 簡易しきい値EnBO参照</p>
     * @param newKeyEnData 参照するキー情報
     */
    public void setKeyEnData(KanniThrhldEnBO newKeyEnData) {
        this.keyEnData = newKeyEnData;
    }
    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append(super.toString());
        sb.append(", ");                                   //
        sb.append("startUpSbt = ");                        //
        sb.append(startUpSbt);                             // 起動元種別
        sb.append(", ");                                   //
        sb.append("reqSbt = ");                            //
        sb.append(reqSbt);                                 // 要求種別
        sb.append(", ");                                   //
        sb.append("chkSbt = ");                            //
        sb.append(chkSbt);                                 // チェック種別
        sb.append(", ");                                   //
        sb.append("selectOpcSbtCd = ");                    //
        sb.append(selectOpcSbtCd);                         // 選択OPC
        sb.append(keyEnData.toString());                   // キー情報
        return sb.toString();
    }
}
