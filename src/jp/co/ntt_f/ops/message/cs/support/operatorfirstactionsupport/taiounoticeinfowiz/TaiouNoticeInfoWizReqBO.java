package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応分類・アラーム作成ウィザード要求BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/17 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 平山 剛士 初版
 */

public class TaiouNoticeInfoWizReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * 対応分類（新規）です。
     */
    public static final int STARTUPSBT_TAIOUBUNRUI_ADD = 1;
    /**
     * 対応分類（変更）です。
     */
    public static final int STARTUPSBT_TAIOUBUNRUI_CHANGE = 2;
    /**
     * アラーム（新規）です。
     */
    public static final int STARTUPSBT_SYSALM_ADD = 3;
    /**
     * アラーム（変更）です。
     */
    public static final int STARTUPSBT_SYSALM_CHANGE = 4;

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
    private TaioubunruiSysalmSetJoEnBO reqEnData = null;
    /**
     * 設定警報内容一覧です。
     */
    private List setupKeihouList = null;
    /**
     * 対応分類名称／アラーム名称です。
     */
    private String taioubunruiAlmNm = null;

    // 以下、サーバのアラーム重複チェックで使用
    /**
     * アラームIDです。
     */
    private long almId = NullValueConstants.LONG_NULL;
    /**
     * 通知開始時間です。
     */
    private int almTuchiTime = NullValueConstants.INT_NULL;
    /**
     * 繰り返し通知間隔です。
     */
    private int tuchiIntv = NullValueConstants.INT_NULL;
    /**
     * 通知解除条件です。
     */
    private int tuchiKaijo = NullValueConstants.INT_NULL;
    /**
     * アラーム名称です。
     */
    private String almNm = null;

    // 以下、サーバの現用チェックで使用
    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;
    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    // 以下、サーバの対応分類・アラーム機能で使用
    /**
     * 警報識別判定CDです。
     */
    private int keihoCd = NullValueConstants.INT_NULL;
    /**
     * 装置現用チェック判定CDです。
     */
    private int sotiCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TaiouNoticeInfoWizReqBO() {
        super();
        reqEnData = new TaioubunruiSysalmSetJoEnBO();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public TaiouNoticeInfoWizReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        reqEnData = new TaioubunruiSysalmSetJoEnBO();
    }

    /**
     * <p>[概 要] 起動元種別を返します。</p>
     * <p>[詳 細] 対応分類・アラーム作成ウィザードの起動元識別（処理区分）</p>
     * <p>[備 考] 1：対応分類（新規）</p>
     * <p>        2：対応分類（変更）</p>
     * <p>        3：アラーム（新規）</p>
     * <p>        4：アラーム（変更）</p>
     * @return 起動元種別
     */
    public int getStartUpSbt() {
        return startUpSbt;
    }
    /**
     * <p>[概 要] 起動元種別を設定します。</p>
     * <p>[詳 細] 対応分類・アラーム作成ウィザードの起動元識別（処理区分）</p>
     * <p>[備 考] 1：対応分類（新規）</p>
     * <p>        2：対応分類（変更）</p>
     * <p>        3：アラーム（新規）</p>
     * <p>        4：アラーム（変更）</p>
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
     * <p>[概 要] キー情報を返します。</p>
     * <p>[詳 細] 対応分類条件En・アラーム設定条件EnのBO</p>
     * <p>        要求時のキーとなる項目のみ設定する</p>
     * <p>[備 考] 対応分類条件En・アラーム設定条件EnBO参照</p>
     * @return キー情報
     */
        public TaioubunruiSysalmSetJoEnBO getKeyData() {
        return reqEnData;
    }
    /**
     * <p>[概 要] キー情報を設定します。</p>
     * <p>[詳 細] 対応分類条件En・アラーム設定条件EnのBO</p>
     * <p>        要求時のキーとなる項目のみ設定する</p>
     * <p>[備 考] 対応分類条件En・アラーム設定条件EnBO参照</p>
     * @param newReqEnData キー情報
     */
    public void setKeyData(TaioubunruiSysalmSetJoEnBO newReqEnData) {
        this.reqEnData = newReqEnData;
    }
    /**
     * <p>[概 要] 設定警報内容一覧リストを返します。</p>
     * <p>[詳 細] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 設定警報内容一覧リスト
     */
    public List getSetupKeihouList() {
        return setupKeihouList;
    }
    /**
     * <p>[概 要] 設定警報内容一覧リストを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newSetupKeihouList 設定警報内容一覧リスト
     */
    public void setSetupKeihouList(List newSetupKeihouList) {
    this.setupKeihouList = newSetupKeihouList;
    }
    /**
     * <p>[概 要] 対応分類名称／アラーム名称を返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 対応分類名称／アラーム名称
     */
    public String getTaioubunruiAlmNm() {
        return taioubunruiAlmNm;
    }
    /**
     * <p>[概 要] 対応分類名称／アラーム名称を設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newTaioubunruiAlmNm 対応分類名称／アラーム名称
     */
    public void setTaioubunruiAlmNm(String newTaioubunruiAlmNm) {
        this.taioubunruiAlmNm = newTaioubunruiAlmNm;
    }
    /**
     * <p>[概 要] アラームIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラームID
     */
    public long getAlmId() {
        return almId;
    }
    /**
     * <p>[概 要] アラームIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmId アラームID
     */
    public void setAlmId(long newAlmId) {
        this.almId = newAlmId;
    }
    /**
     * <p>[概 要] 通知開始時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知開始時間
     */
    public int getAlmTuchiTime() {
        return almTuchiTime;
    }
    /**
     * <p>[概 要] 通知開始時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmTuchiTime 通知開始時間
     */
    public void setAlmTuchiTime(int newAlmTuchiTime) {
        this.almTuchiTime = newAlmTuchiTime;
    }
    /**
     * <p>[概 要] 繰り返し通知間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し通知間隔
     */
    public int getTuchiIntv() {
        return tuchiIntv;
    }
    /**
     * <p>[概 要] 繰り返し通知間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiIntv 繰り返し通知間隔
     */
    public void setTuchiIntv(int newTuchiIntv) {
        this.tuchiIntv = newTuchiIntv;
    }
    /**
     * <p>[概 要] 通知解除条件を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知解除条件
     */
    public int getTuchiKaijo() {
        return tuchiKaijo;
    }
    /**
     * <p>[概 要] 通知解除条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiKaijo 通知解除条件
     */
    public void setTuchiKaijo(int newTuchiKaijo) {
        this.tuchiKaijo = newTuchiKaijo;
    }
    /**
     * <p>[概 要] アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称
     */
    public String getAlmNm() {
        return almNm;
    }
    /**
     * <p>[概 要] アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmNm アラーム名称
     */
    public void setAlmNm(String newAlmNm) {
        this.almNm = newAlmNm;
    }
    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }
    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }
    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }
    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[備 考] サーバから取得、設定した値を設定</p>
     * <p>[備 考] 特にありません</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        this.scCd = newScCd;
    }
    /**
     * <p>[概 要] 警報識別判定CDを返します。</p>
     * <p>[備 考] 1：地気変化通知</p>
     * <p>[備 考] 2：時間しきい値1</p>
     * <p>[備 考] 3：時間しきい値2</p>
     * <p>[備 考] 4：監視上限</p>
     * <p>[備 考] 5：監視下限</p>
     * <p>[備 考] 6：マクロ警報</p>
     *      * @return 警報識別判定CD
     */
    public int getKeihoCd() {
        return keihoCd;
    }
    /**
     * <p>[概 要] 警報識別判定CDを設定します。</p>
     * <p>[備 考] 1：地気変化通知</p>
     * <p>[備 考] 2：時間しきい値1</p>
     * <p>[備 考] 3：時間しきい値2</p>
     * <p>[備 考] 4：監視上限</p>
     * <p>[備 考] 5：監視下限</p>
     * <p>[備 考] 6：マクロ警報</p>
     * @param newKeihoCd 警報識別判定CD
     */
    public void setKeihoCd(int newKeihoCd) {
        this.keihoCd = newKeihoCd;
    }
    /**
     * <p>[概 要] 装置現用チェック判定CDを返します。</p>
     * <p>[備 考] 1：監視装置</p>
     * <p>[備 考] 2：センタ接続装置</p>
     * <p>[備 考] 3：情報転送装置</p>
     * <p>[備 考] 4：情報転送装置ユニット</p>
     *      * @return 装置現用チェック判定CD
     */
    public int getSotiCd() {
        return sotiCd;
    }
    /**
     * <p>[概 要] 装置現用チェック判定CDを設定します。</p>
     * <p>[備 考] 1：監視装置</p>
     * <p>[備 考] 2：センタ接続装置</p>
     * <p>[備 考] 3：情報転送装置</p>
     * <p>[備 考] 4：情報転送装置ユニット</p>
     * @param newSotiCd 装置現用チェック判定CD
     */
    public void setSotiCd(int newSotiCd) {
        this.sotiCd = newSotiCd;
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
        sb.append(reqEnData.toString());                   // キー情報
        if (setupKeihouList != null) {                    // 警報内容一覧リストNULLチェック
            sb.append(setupKeihouList.toString());         // 警報内容一覧リスト
        }
        sb.append(", ");                                   //
        sb.append("taioubunruiAlmNm = ");                  //
        sb.append(taioubunruiAlmNm);                       // 対応分類名称／アラーム名称
        sb.append(", ");                                   //
        sb.append("almId = ");                             //
        sb.append(almId);                                  // アラームID
        sb.append(", ");                                   //
        sb.append("almTuchiTime = ");                      //
        sb.append(almTuchiTime);                           // 通知開始時間
        sb.append(", ");                                   //
        sb.append("tuchiIntv = ");                         //
        sb.append(tuchiIntv);                              // 繰り返し通知間隔
        sb.append(", ");                                   //
        sb.append("tuchiKaijo = ");                        //
        sb.append(tuchiKaijo);                             // 通知解除条件
        sb.append(", ");                                   //
        sb.append("almNm = ");                             //
        sb.append(almNm);                                  // アラーム名称
        sb.append(", ");                                   //
        sb.append("eigyoCd = ");                           //
        sb.append(eigyoCd);                                // 県域支店CD
        sb.append(", ");                                   //
        sb.append("scCd = ");                              //
        sb.append(scCd);                                   // サービスセンタCD
        sb.append(", ");                                   //
        sb.append("keihoCd = ");                           //
        sb.append(keihoCd);                                // 警報識別判定CD
        sb.append(", ");                                   //
        sb.append("sotiCd = ");                            //
        sb.append(sotiCd);                                 // 装置現用チェック判定CD
        return sb.toString();
    }
}
