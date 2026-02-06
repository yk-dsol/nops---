package jp.co.ntt_f.ops.common.bizcomponent.eventhistory;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 操作履歴登録パラメータクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/07/21 CWK2-0251PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 山崎 晃 初版
 * @author 2006/07/21 山口 優 CWK2-0251PT2 項目自動設定対応
 */
public final class EventHistoryManageBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryManageBO.java,v 1.3 2017/06/26 09:38:37 chin Exp $";

    /**
     * 項番ＩＤ設定値の定数です。(情報取得)
     */
    public static final String ITEMNUMID_SELECT = "1";

    /**
     * 項番ＩＤ設定値の定数です。(情報登録)
     */
    public static final String ITEMNUMID_INSERT = "2";

    /**
     * 項番ＩＤ設定値の定数です。(情報更新)
     */
    public static final String ITEMNUMID_UPDATE = "3";

    /**
     * 項番ＩＤ設定値の定数です。(情報削除)
     */
    public static final String ITEMNUMID_DELETE = "4";

    /**
     * 項番ＩＤ設定値の定数です。(その他)
     */
    public static final String ITEMNUMID_OTHER = "5";

    /**
     * リクエストデータから操作履歴登録パラメータを取得するKEY。
     */
    public static final String EVENT_HISTORY_MANAGE_KEY = "EVENT_HISTORY_MANAGE";

    /**
     * ブロック支店ＣＤを取得するKEYです。
     */
    public static final String SITEN_CD_KEY = "A_SITEN_CD";

    /**
     * ブロック支店履歴ＩＤを取得するKEYです。
     */
    public static final String SITEN_RID_KEY = "A_SITEN_RID";

    /**
     * 県域支店ＣＤを取得するKEYです。
     */
    public static final String EIGYO_CD_KEY = "A_EIGYO_CD";

    /**
     * 県域支店履歴ＩＤを取得するKEYです。
     */
    public static final String EIGYO_RID_KEY = "A_EIGYO_RID";

    /**
     * サービスセンタＣＤを取得するKEYです。
     */
    public static final String SC_CD_KEY = "A_SC_CD";

    /**
     * サービスセンタ履歴ＩＤを取得するKEYです。
     */
    public static final String SC_RID_KEY = "A_SC_RID";

    /**
     * ビルＩＤを取得するKEYです。
     */
    public static final String BILL_ID_KEY = "A_BILL_ID";

    /**
     * ビル履歴ＩＤを取得するKEYです。
     */
    public static final String BILL_RID_KEY = "A_BILL_RID";

    // CWK2-0251 PT2 追加開始
    /**
     * 設置フロアＣＤを取得するKEYです。
     */
    public static final String FLOOR_CD_KEY = "A_FLOOR_CD";
    // CWK2-0251 PT2 追加終了

    /**
     * 資産管理会社ＣＤを取得するKEYです。
     */
    public static final String SISNKAI_CD_KEY = "A_SISNKAI_CD";

    /**
     * 資産管理会社履歴ＩＤを取得するKEYです。
     */
    public static final String SISNKAI_RID_KEY = "A_SISNKAI_RID";

    /**
     * 資産管理事業所ＣＤを取得するKEYです。
     */
    public static final String SISNJGSH_CD_KEY = "A_SISNJGSH_CD";

    /**
     * 資産管理事業所履歴ＩＤを取得するKEYです。
     */
    public static final String SISNJGSH_RID_KEY = "A_SISNJGSH_RID";

    /**
     * 監視装置ＩＤを取得するKEYです。
     */
    public static final String SOTI_ID_KEY = "A_SOTI_ID";

    /**
     * 監視装置履歴ＩＤを取得するKEYです。
     */
    public static final String SOTI_RID_KEY = "A_SOTI_RID";

    /**
     * 項番ＩＤです。
     */
    private String itemNumId = null;

    /**
     * イベント種別ＣＤです。
     */
    private int eventSbt = NullValueConstants.INT_NULL;

    /**
     * イベント内容です。
     */
    private String eventNaiyo = null;

    /**
     * ユーザ区分名称です。
     */
    private String userkbnNm = null;

    /**
     * ブロック支店ＣＤです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店履歴ＩＤです。
     */
    private long sitenRid = NullValueConstants.LONG_NULL;

    /**
     * 県域支店ＣＤです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店履歴ＩＤです。
     */
    private long eigyoRid = NullValueConstants.LONG_NULL;

    /**
     * サービスセンタＣＤです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ履歴ＩＤです。
     */
    private long scRid = NullValueConstants.LONG_NULL;

    /**
     * ビルＩＤです。
     */
    private String billId = null;

    /**
     * ビル履歴ＩＤです。
     */
    private long billRid = NullValueConstants.LONG_NULL;

    /**
     * ビル名称（混在）です。
     */
    private String billTaNm = null;

    /**
     * 設置フロアＣＤです。
     */
    private int floorCd = NullValueConstants.INT_NULL;

    /**
     * 設置フロア名称です。
     */
    private String floorNm = null;

    /**
     * 設置フロア名称（混在）です。
     */
    private String floorTaNm = null;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 監視装置履歴ＩＤです。
     */
    private long ksouchiRid = NullValueConstants.LONG_NULL;

    /**
     * 対応装置名称です。
     */
    private String taiouSotNm = null;

    /**
     * 資産管理会社ＣＤ（ビル）です。
     */
    private int sisnkaiBiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社履歴ＩＤ（ビル）です。
     */
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社ＣＤ（装置・混在）です。
     */
    private int sisnkaiSotaCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社履歴ＩＤ（装置）です。
     */
    private long sisnkaiSoRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社ＣＤです。
     */
    private int sisnkaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理会社履歴ＩＤです。
     */
    private long sisnkaiRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理会社名称（混在）です。
     */
    private String sisnkaiTaNm = null;

    /**
     * 資産管理事業所ＣＤです。
     */
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所履歴ＩＤです。
     */
    private long sisnjgshRid = NullValueConstants.LONG_NULL;

    /**
     * 警報内容名称です。
     */
    private String keihouNm = null;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * 使用するDBLINK名です。
     */
    private String dblinkNm = null;

    /**
     * 使用する内容置換文字列です。
     */
    private String[] eventContentsValues = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EventHistoryManageBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 引数に指定されたメッセージの共通フィールドの内容を全てコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param original コピー元のメッセージ
     */
    public EventHistoryManageBO(AbstractCsMessage original) {

        super(original);

    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 引数に指定されたメッセージの共通フィールドの内容を全てコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param original コピー元のメッセージ
     */
    public EventHistoryManageBO(AbstractNodeMessage original) {

        super.setMessageId(original.getMessageId());
        super.setClientId(original.getClientId());
        super.setOpcSbtCd(original.getOpcSbtCd().getValue());
        super.setUserId(original.getUserId());
        super.setPersonalUserId(original.getPersonalUserId().getValue());
        super.setPersonalUserName(original.getPersonalUserId().getValue());
        super.setCompanyNm(original.getCompanyNm().getValue());
        super.setBusyoNm(original.getBusyoNm().getValue());
        super.setTermId(original.getTermId().getValue());
        super.setUserKbnCd(original.getUserKbnCd().getValue());
        super.setSenderFunctionId(original.getSenderFunctionId().getValue());
        super.setSenderFunctionName(original.getSenderFunctionName().getValue());
        super.setSenderIpAddress(original.getSenderIpAddress().getValue());

    }

    /**
     * <p>[概 要] ビルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ＩＤ
     */
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ＩＤ
     */
    public void setBillRid(long newBillRid) {
        billRid = newBillRid;
    }

    /**
     * <p>[概 要] ビル名称（混在）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称（混在）
     */
    public String getBillTaNm() {
        return billTaNm;
    }

    /**
     * <p>[概 要] ビル名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillTaNm ビル名称（混在）
     */
    public void setBillTaNm(String newBillTaNm) {
        billTaNm = newBillTaNm;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ＩＤ
     */
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ＩＤ
     */
    public void setEigyoRid(long newEigyoRid) {
        eigyoRid = newEigyoRid;
    }

    /**
     * <p>[概 要] イベント内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント内容
     */
    public String getEventNaiyo() {
        return eventNaiyo;
    }

    /**
     * <p>[概 要] イベント内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventNaiyo イベント内容
     */
    public void setEventNaiyo(String newEventNaiyo) {
        eventNaiyo = newEventNaiyo;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public int getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(int newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称（混在）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称（混在）
     */
    public String getFloorTaNm() {
        return floorTaNm;
    }

    /**
     * <p>[概 要] 設置フロア名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorTaNm 設置フロア名称（混在）
     */
    public void setFloorTaNm(String newFloorTaNm) {
        floorTaNm = newFloorTaNm;
    }

    /**
     * <p>[概 要] 項番ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 項番ＩＤ
     */
    public String getItemNumId() {
        return itemNumId;
    }

    /**
     * <p>[概 要] 項番ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対象処理にて使用されるディシジョンポイントを設定する。</p>
     * @param newItemNumId 項番ＩＤ
     */
    public void setItemNumId(String newItemNumId) {
        itemNumId = newItemNumId;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {
        keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ＩＤ
     */
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ＩＤ
     */
    public void setKsouchiRid(long newKsouchiRid) {
        ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ＩＤ
     */
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
     */
    public void setScRid(long newScRid) {
        scRid = newScRid;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(int newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ＩＤ
     */
    public long getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ＩＤ
     */
    public void setSisnjgshRid(long newSisnjgshRid) {
        sisnjgshRid = newSisnjgshRid;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（ビル）
     */
    public int getSisnkaiBiCd() {
        return sisnkaiBiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBiCd 資産管理会社ＣＤ（ビル）
     */
    public void setSisnkaiBiCd(int newSisnkaiBiCd) {
        sisnkaiBiCd = newSisnkaiBiCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ（ビル）
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ＩＤ（ビル）
     */
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ
     */
    public long getSisnkaiSoRid() {
        return sisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoRid 資産管理会社履歴ＩＤ（装置）
     */
    public void setSisnkaiSoRid(long newSisnkaiSoRid) {
        sisnkaiSoRid = newSisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ（装置・混在）
     */
    public int getSisnkaiSotaCd() {
        return sisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSotaCd 資産管理会社ＣＤ（装置・混在）
     */
    public void setSisnkaiSotaCd(int newSisnkaiSotaCd) {
        sisnkaiSotaCd = newSisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ
     */
    public long getSisnkaiRid() {
        return sisnkaiRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiRid 資産管理会社履歴ＩＤ
     */
    public void setSisnkaiRid(long newSisnkaiRid) {
        sisnkaiRid = newSisnkaiRid;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（混在）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称（混在）
     */
    public String getSisnkaiTaNm() {
        return sisnkaiTaNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiTaNm 資産管理会社名称（混在）
     */
    public void setSisnkaiTaNm(String newSisnkaiTaNm) {
        sisnkaiTaNm = newSisnkaiTaNm;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ＩＤ
     */
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ＩＤ
     */
    public void setSitenRid(long newSitenRid) {
        sitenRid = newSitenRid;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 対応装置名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置名称
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    /**
     * <p>[概 要] 対応装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouSotNm 対応装置名称
     */
    public void setTaiouSotNm(String newTaiouSotNm) {
        taiouSotNm = newTaiouSotNm;
    }

    /**
     * <p>[概 要] イベント種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント種別ＣＤ
     */
    public int getEventSbt() {
        return eventSbt;
    }

    /**
     * <p>[概 要] イベント種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventSbt イベント種別ＣＤ
     */
    public void setEventSbt(int newEventSbt) {
        eventSbt = newEventSbt;
    }

    /**
     * <p>[概 要] ユーザ区分名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分名称
     */
    public String getUserkbnNm() {
        return userkbnNm;
    }

    /**
     * <p>[概 要] ユーザ区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserkbnNm ユーザ区分名称
     */
    public void setUserkbnNm(String newUserkbnNm) {
        userkbnNm = newUserkbnNm;
    }

    /**
     * <p>[概 要] DBLink名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 値取得時、空文字のnull値変換をおこなう。</p>
     * @return DBLink名
     */
    public String getDblinkNm() {
        return dblinkNm == "" ? null : dblinkNm;
    }

    /**
     * <p>[概 要] DBLink名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDblinkNm DBLink名
     */
    public void setDblinkNm(String newDblinkNm) {
        dblinkNm = newDblinkNm;
    }

    /**
     * <p>[概 要] 内容置換文字列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 内容置換文字列
     */
    public String[] getEventContentsValues() {
        return eventContentsValues;
    }

    /**
     * <p>[概 要] 内容置換文字列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEventContentsValues 内容置換文字列
     */
    public void setEventContentsValues(String[] newEventContentsValues) {
        eventContentsValues = newEventContentsValues;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", itemNumId = ");
        sb.append(itemNumId);
        sb.append(", eventSbt = ");
        sb.append(eventSbt);
        sb.append(", eventNaiyo = ");
        sb.append(eventNaiyo);
        sb.append(", userkbnNm = ");
        sb.append(userkbnNm);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenRid = ");
        sb.append(sitenRid);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scRid = ");
        sb.append(scRid);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billRid = ");
        sb.append(billRid);
        sb.append(", billTaNm = ");
        sb.append(billTaNm);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", floorTaNm = ");
        sb.append(floorTaNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);
        sb.append(", sisnkaiBiCd = ");
        sb.append(sisnkaiBiCd);
        sb.append(", sisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        sb.append(", sisnkaiSotaCd = ");
        sb.append(sisnkaiSotaCd);
        sb.append(", sisnkaiSoRid = ");
        sb.append(sisnkaiSoRid);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshRid = ");
        sb.append(sisnjgshRid);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", dblinkNm = ");
        sb.append(dblinkNm);
        sb.append(", eventContentsValues = {");
         if (eventContentsValues == null) {
            sb.append(eventContentsValues);

        } else {
            int len = eventContentsValues.length;
            for (int i = 0; i < len; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(eventContentsValues[i]);
            }
        }
        sb.append("}");


        return sb.toString();
    }
}

/*
 * $Log: EventHistoryManageBO.java,v $
 * Revision 1.3  2017/06/26 09:38:37  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
