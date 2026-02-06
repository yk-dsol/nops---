package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 時間しきい値警報発生情報検索用のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2008/01/11 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2008/01/11 李 哲換 v3_2-35 変更
 */
final class TimeThrhldAlarmSelectBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TimeThrhldAlarmSelectBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
   public static final String MESSAGE_KEY = "TimeThrhldAlarmSelectBO";

    /**
     * 地気ＩＤです。
    **/
    private String chikiId;

    /**
     * 情報転送装置ＩＤです。
    **/
    private String xferId;

    /**
     * 監視装置ＩＤです。
    **/
    private String sotiId;

    /**
     * 警報内容ＣＤです。
    **/
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値１対象フラグです。
    **/
    private byte tm1Flg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値１設定値です。
    **/
    private int tm1Value = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値１警報種別ＣＤです。
    **/
    private short tm1KhsbtCd = NullValueConstants.SHORT_NULL;

    /**
     * 時間しきい値１対応分類ＣＤです。
    **/
    private short tm1ThbriCd = NullValueConstants.SHORT_NULL;

    /**
     * 時間しきい値１停電マスクフラグです。
    **/
    private byte tm1TmaskFlg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値１作業警報マスクフラグです。
    **/
    private byte tm1MaskFlg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値１自動配信対象フラグです。
    **/
    private byte tm1DelivFlg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値１自動対応管理フラグです。
    **/
    private byte tm1TaioFlg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値１マクロ警報対象フラグです。
    **/
    private byte tm1MacroFlg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値２対象フラグです。
    **/
    private byte tm2Flg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値２設定値です。
    **/
    private int tm2Value = NullValueConstants.INT_NULL;

    /**
     * 時間しきい値２警報種別ＣＤです。
    **/
    private short tm2KhsbtCd = NullValueConstants.SHORT_NULL;

    /**
     * 時間しきい値２対応分類ＣＤです。
    **/
    private short tm2ThbriCd = NullValueConstants.SHORT_NULL;

    /**
     * 時間しきい値２停電マスクフラグです。
    **/
    private byte tm2TmaskFlg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値２作業警報マスクフラグです。
    **/
    private byte tm2MaskFlg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値２自動配信対象フラグです。
    **/
    private byte tm2DelivFlg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値２自動対応管理フラグです。
    **/
    private byte tm2TaioFlg = NullValueConstants.BYTE_NULL;

    /**
     * 時間しきい値２マクロ警報対象フラグです。
    **/
    private byte tm2MacroFlg = NullValueConstants.BYTE_NULL;

    /**
     * センタ接続装置ＩＤです。
    **/
    private String centerDivId;

    /**
     * 警報内容名称です。
    **/
    private String keihouNm;

    /**
     * 警報種別名称(時間しきい値１)です。
    **/
    private String tm1KeihousbtNm;

    /**
     * 警報種別名称(時間しきい値２)です。
    **/
    private String tm2KeihousbtNm;

    /**
     * 対応分類名称(時間しきい値１)です。
    **/
    private String tm1TaioubunruiNm;

    /**
     * 対応分類名称(時間しきい値２)です。
    **/
    private String tm2TaioubunruiNm;

    /**
     * 監視装置履歴ＩＤです。
    **/
    private long ksouchiRid = NullValueConstants.LONG_NULL;

    /**
     * ブロック支店ＣＤです。
    **/
    private short sitenCd = NullValueConstants.SHORT_NULL;

    /**
     * 県域支店ＣＤです。
    **/
    private short eigyoCd = NullValueConstants.SHORT_NULL;

    /**
     * サービスセンタＣＤです。
    **/
    private short scCd = NullValueConstants.SHORT_NULL;

    /**
     * ビルＩＤです。
    **/
    private String billId;

    /**
     * 設置フロアＣＤです。
    **/
    private short floorCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理会社ＣＤです。
    **/
    private short sisnkaiCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理事業本部ＣＤです。
    **/
    private short sisnjghbCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理事業部ＣＤです。
    **/
    private short sisnjgbuCd = NullValueConstants.SHORT_NULL;

    /**
     * 資産管理事業所ＣＤです。
    **/
    private int sisnjgshCd = NullValueConstants.INT_NULL;

    /**
     * ユニット数です。
    **/
    private short unitSu = NullValueConstants.SHORT_NULL;

    /**
     * 新設中モードフラグです。
    **/
    private byte sinsetuFlg = NullValueConstants.BYTE_NULL;

    /**
     * ブロック支店履歴ＩＤです。
    **/
    private long sitenRid = NullValueConstants.LONG_NULL;

    /**
     * 県域支店履歴ＩＤです。
    **/
    private long eigyoRid = NullValueConstants.LONG_NULL;

    /**
     * サービスセンタ履歴ＩＤです。
    **/
    private long scRid = NullValueConstants.LONG_NULL;

    /**
     * 設置フロア名称です。
    **/
    private String floorNm;

    /**
     * 資産管理会社履歴ＩＤ(監視装置)です。
    **/
    private long sisnkaiRid = NullValueConstants.LONG_NULL;

    /**
     * 資産管理事業所履歴ＩＤです。
    **/
    private long sisnjgshRid = NullValueConstants.LONG_NULL;

    /**
     * ビル履歴ＩＤです。
    **/
    private long billRid = NullValueConstants.LONG_NULL;

    /**
     * ビルランクＣＤです。
    **/
    private byte blrankCd = NullValueConstants.BYTE_NULL;

    /**
     * 資産管理会社履歴ＩＤ(ビル)です。
    **/
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    //v3_2-35 追加開始
    /**
     * 資産管理会社CD(ビル)です。
     */
    private short sisnkaiBillCd = NullValueConstants.SHORT_NULL;
     //v3_2-35 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TimeThrhldAlarmSelectBO() {
        super();
    }

    /**
     * <p>[概 要] 地気ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ＩＤ
    **/
    public String getChikiId() {
        return chikiId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ＩＤ
    **/
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
    **/
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
    **/
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 時間しきい値１１対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１１対象フラグ
    **/
    public byte getTm1Flg() {
        return tm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値１設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１設定値
    **/
    public int getTm1Value() {
        return tm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値１警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１警報種別ＣＤ
    **/
    public short getTm1KhsbtCd() {
        return tm1KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値１対応分類ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１対応分類ＣＤ
    **/
    public short getTm1ThbriCd() {
        return tm1ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値１停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１停電マスクフラグ
    **/
    public byte getTm1TmaskFlg() {
        return tm1TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値１作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１作業警報マスクフラグ
    **/
    public byte getTm1MaskFlg() {
        return tm1MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値１自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１自動配信対象フラグ
    **/
    public byte getTm1DelivFlg() {
        return tm1DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値１自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１自動対応管理フラグ
    **/
    public byte getTm1TaioFlg() {
        return tm1TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値１マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１マクロ警報対象フラグ
    **/
    public byte getTm1MacroFlg() {
        return tm1MacroFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２対象フラグ
    **/
    public byte getTm2Flg() {
        return tm2Flg;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２設定値
    **/
    public int getTm2Value() {
        return tm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値２警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２警報種別ＣＤ
    **/
    public short getTm2KhsbtCd() {
        return tm2KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値２対応分類ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２対応分類ＣＤ
    **/
    public short getTm2ThbriCd() {
        return tm2ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値２停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２停電マスクフラグ
    **/
    public byte getTm2TmaskFlg() {
        return tm2TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２作業警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２作業警報マスクフラグ
    **/
    public byte getTm2MaskFlg() {
        return tm2MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２自動配信対象フラグ
    **/
    public byte getTm2DelivFlg() {
        return tm2DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２自動対応管理フラグ
    **/
    public byte getTm2TaioFlg() {
        return tm2TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２マクロ警報対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２マクロ警報対象フラグ
    **/
    public byte getTm2MacroFlg() {
        return tm2MacroFlg;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
    **/
    public String getCenterDivId() {
        return centerDivId;
    }

    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
    **/
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報種別名称(時間しきい値)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称(時間しきい値１)
    **/
    public String getTm1KeihousbtNm() {
        return tm1KeihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称(時間しきい値)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称(時間しきい値２)
    **/
    public String getTm2KeihousbtNm() {
        return tm2KeihousbtNm;
    }

    /**
     * <p>[概 要] 対応分類名称(時間しきい値)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称(時間しきい値１)
    **/
    public String getTm1TaioubunruiNm() {
        return tm1TaioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称(時間しきい値)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称(時間しきい値２)
    **/
    public String getTm2TaioubunruiNm() {
        return tm2TaioubunruiNm;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置履歴ＩＤ
    **/
    public long getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
    **/
    public short getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
    **/
    public short getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
    **/
    public short getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
    **/
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
    **/
    public short getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
    **/
    public short getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部ＣＤ
    **/
    public short getSisnjghbCd() {
        return sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部ＣＤ
    **/
    public short getSisnjgbuCd() {
        return sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
    **/
    public int getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユニット数
    **/
    public short getUnitSu() {
        return unitSu;
    }

    /**
     * <p>[概 要] 新設中モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新設中モードフラグ
    **/
    public byte getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店履歴ＩＤ
    **/
    public long getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店履歴ＩＤ
    **/
    public long getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ履歴ＩＤ
    **/
    public long getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロア名称
    **/
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ(監視装置)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ(監視装置)
    **/
    public long getSisnkaiRid() {
        return sisnkaiRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所履歴ＩＤ
    **/
    public long getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル履歴ＩＤ
    **/
    public long getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビルランクＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルランクＣＤ
    **/
    public byte getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ＩＤ(ビル)
    **/
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/08　v3_2-35 追加</p>
     * @return 資産管理会社CD(ビル)
    */
    public short getSisnkaiBillCd() {
          return sisnkaiBillCd;
    }

    /**
     * <p>[概 要] 地気ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ＩＤ
    **/
    public void setChikiId(String newChikiId) {
        this.chikiId = newChikiId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
    **/
    public void setXferId(String newXferId) {
        this.xferId = newXferId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
    **/
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ
    **/
    public void setKeihouCd(int newKeihouCd) {
        this.keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 時間しきい値１対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Flg 時間しきい値１対象フラグ
    **/
    public void setTm1Flg(byte newTm1Flg) {
        this.tm1Flg = newTm1Flg;
    }

    /**
     * <p>[概 要] 時間しきい値１設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1Value 時間しきい値１設定値
    **/
    public void setTm1Value(int newTm1Value) {
        this.tm1Value = newTm1Value;
    }

    /**
     * <p>[概 要] 時間しきい値１警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1KhsbtCd 時間しきい値１警報種別ＣＤ
    **/
    public void setTm1KhsbtCd(short newTm1KhsbtCd) {
        this.tm1KhsbtCd = newTm1KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値１対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1ThbriCd 時間しきい値１対応分類ＣＤ
    **/
    public void setTm1ThbriCd(short newTm1ThbriCd) {
        this.tm1ThbriCd = newTm1ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値１停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1TmaskFlg 時間しきい値１停電マスクフラグ
    **/
    public void setTm1TmaskFlg(byte newTm1TmaskFlg) {
        this.tm1TmaskFlg = newTm1TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値１作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1MaskFlg 時間しきい値１作業警報マスクフラグ
    **/
    public void setTm1MaskFlg(byte newTm1MaskFlg) {
        this.tm1MaskFlg = newTm1MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値１自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1DelivFlg 時間しきい値１自動配信対象フラグ
    **/
    public void setTm1DelivFlg(byte newTm1DelivFlg) {
        this.tm1DelivFlg = newTm1DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値１自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1TaioFlg 時間しきい値１自動対応管理フラグ
    **/
    public void setTm1TaioFlg(byte newTm1TaioFlg) {
        this.tm1TaioFlg = newTm1TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値１マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1MacroFlg 時間しきい値１マクロ警報対象フラグ
    **/
    public void setTm1MacroFlg(byte newTm1MacroFlg) {
        this.tm1MacroFlg = newTm1MacroFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Flg 時間しきい値２対象フラグ
    **/
    public void setTm2Flg(byte newTm2Flg) {
        this.tm2Flg = newTm2Flg;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2Value 時間しきい値２設定値
    **/
    public void setTm2Value(int newTm2Value) {
        this.tm2Value = newTm2Value;
    }

    /**
     * <p>[概 要] 時間しきい値２警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2KhsbtCd 時間しきい値２警報種別ＣＤ
    **/
    public void setTm2KhsbtCd(short newTm2KhsbtCd) {
        this.tm2KhsbtCd = newTm2KhsbtCd;
    }

    /**
     * <p>[概 要] 時間しきい値２対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2ThbriCd 時間しきい値２対応分類ＣＤ
    **/
    public void setTm2ThbriCd(short newTm2ThbriCd) {
        this.tm2ThbriCd = newTm2ThbriCd;
    }

    /**
     * <p>[概 要] 時間しきい値２停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2TmaskFlg 時間しきい値２停電マスクフラグ
    **/
    public void setTm2TmaskFlg(byte newTm2TmaskFlg) {
        this.tm2TmaskFlg = newTm2TmaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２作業警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2MaskFlg 時間しきい値２作業警報マスクフラグ
    **/
    public void setTm2MaskFlg(byte newTm2MaskFlg) {
        this.tm2MaskFlg = newTm2MaskFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2DelivFlg 時間しきい値２自動配信対象フラグ
    **/
    public void setTm2DelivFlg(byte newTm2DelivFlg) {
        this.tm2DelivFlg = newTm2DelivFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2TaioFlg 時間しきい値２自動対応管理フラグ
    **/
    public void setTm2TaioFlg(byte newTm2TaioFlg) {
        this.tm2TaioFlg = newTm2TaioFlg;
    }

    /**
     * <p>[概 要] 時間しきい値２マクロ警報対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2MacroFlg 時間しきい値２マクロ警報対象フラグ
    **/
    public void setTm2MacroFlg(byte newTm2MacroFlg) {
        this.tm2MacroFlg = newTm2MacroFlg;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
    **/
    public void setCenterDivId(String newCenterDivId) {
        this.centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
    **/
    public void setKeihouNm(String newKeihouNm) {
        this.keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 警報種別名称(時間しきい値１)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1KeihousbtNm 警報種別名称(時間しきい値１)
    **/
    public void setTm1KeihousbtNm(String newTm1KeihousbtNm) {
        this.tm1KeihousbtNm = newTm1KeihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称(時間しきい値２)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2KeihousbtNm 警報種別名称(時間しきい値２)
    **/
    public void setTm2KeihousbtNm(String newTm2KeihousbtNm) {
        this.tm2KeihousbtNm = newTm2KeihousbtNm;
    }

    /**
     * <p>[概 要] 対応分類名称(時間しきい値１)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm1TaioubunruiNm 対応分類名称(時間しきい値１)
    **/
    public void setTm1TaioubunruiNm(String newTm1TaioubunruiNm) {
        this.tm1TaioubunruiNm = newTm1TaioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称(時間しきい値２)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTm2TaioubunruiNm 対応分類名称(時間しきい値２)
    **/
    public void setTm2TaioubunruiNm(String newTm2TaioubunruiNm) {
        this.tm2TaioubunruiNm = newTm2TaioubunruiNm;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ＩＤ
    **/
    public void setKsouchiRid(long newKsouchiRid) {
        this.ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
    **/
    public void setSitenCd(short newSitenCd) {
        this.sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
    **/
    public void setEigyoCd(short newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
    **/
    public void setScCd(short newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
    **/
    public void setBillId(String newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
    **/
    public void setFloorCd(short newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社ＣＤ
    **/
    public void setSisnkaiCd(short newSisnkaiCd) {
        this.sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部ＣＤ
    **/
    public void setSisnjghbCd(short newSisnjghbCd) {
        this.sisnjghbCd = newSisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部ＣＤ
    **/
    public void setSisnjgbuCd(short newSisnjgbuCd) {
        this.sisnjgbuCd = newSisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
    **/
    public void setSisnjgshCd(int newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット数
    **/
    public void setUnitSu(short newUnitSu) {
        this.unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] 新設中モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中モードフラグ
    **/
    public void setSinsetuFlg(byte newSinsetuFlg) {
        this.sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ＩＤ
    **/
    public void setSitenRid(long newSitenRid) {
        this.sitenRid = newSitenRid;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ＩＤ
    **/
    public void setEigyoRid(long newEigyoRid) {
        this.eigyoRid = newEigyoRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
    **/
    public void setScRid(long newScRid) {
        this.scRid = newScRid;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
    **/
    public void setFloorNm(String newFloorNm) {
        this.floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ(監視装置)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiRid 資産管理会社履歴ＩＤ(監視装置)
    **/
    public void setSisnkaiRid(long newSisnkaiRid) {
        this.sisnkaiRid = newSisnkaiRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ＩＤ
    **/
    public void setSisnjgshRid(long newSisnjgshRid) {
        this.sisnjgshRid = newSisnjgshRid;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ＩＤ
    **/
    public void setBillRid(long newBillRid) {
        this.billRid = newBillRid;
    }

    /**
     * <p>[概 要] ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクＣＤ
    **/
    public void setBlrankCd(byte newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ＩＤ(ビル)
    **/
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        this.sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社CD(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/08　v3_2-35 追加</p>
     * @param newSisnkaiBillCd 資産管理会社CD(ビル)
     */
    public void setSisnkaiBillCd(short newSisnkaiBillCd) {
          this.sisnkaiBillCd = newSisnkaiBillCd;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("ChikiId = ");
        sb.append(chikiId);
        sb.append(", XferId = ");
        sb.append(xferId);
        sb.append(", SotiId = ");
        sb.append(sotiId);
        sb.append(", KeihouCd = ");
        sb.append(keihouCd);
        sb.append(", Tm1Flg = ");
        sb.append(tm1Flg);
        sb.append(", Tm1Value = ");
        sb.append(tm1Value);
        sb.append(", Tm1KhsbtCd = ");
        sb.append(tm1KhsbtCd);
        sb.append(", Tm1ThbriCd = ");
        sb.append(tm1ThbriCd);
        sb.append(", Tm1TmaskFlg = ");
        sb.append(tm1TmaskFlg);
        sb.append(", Tm1MaskFlg = ");
        sb.append(tm1MaskFlg);
        sb.append(", Tm1DelivFlg = ");
        sb.append(tm1DelivFlg);
        sb.append(", Tm1TaioFlg = ");
        sb.append(tm1TaioFlg);
        sb.append(", Tm1MacroFlg = ");
        sb.append(tm1MacroFlg);
        sb.append(", Tm2Flg = ");
        sb.append(tm2Flg);
        sb.append(", Tm2Value = ");
        sb.append(tm2Value);
        sb.append(", Tm2KhsbtCd = ");
        sb.append(tm2KhsbtCd);
        sb.append(", Tm2ThbriCd = ");
        sb.append(tm2ThbriCd);
        sb.append(", Tm2TmaskFlg = ");
        sb.append(tm2TmaskFlg);
        sb.append(", Tm2MaskFlg = ");
        sb.append(tm2MaskFlg);
        sb.append(", Tm2DelivFlg = ");
        sb.append(tm2DelivFlg);
        sb.append(", Tm2TaioFlg = ");
        sb.append(tm2TaioFlg);
        sb.append(", Tm2MacroFlg = ");
        sb.append(tm2MacroFlg);
        sb.append(", CenterDivId = ");
        sb.append(centerDivId);
        sb.append(", KeihouNm = ");
        sb.append(keihouNm);
        sb.append(", Tm1KeihousbtNm = ");
        sb.append(tm1KeihousbtNm);
        sb.append(", Tm2KeihousbtNm = ");
        sb.append(tm2KeihousbtNm);
        sb.append(", Tm1TaiobunruiNm = ");
        sb.append(tm1TaioubunruiNm);
        sb.append(", Tm2TaiobunruiNm = ");
        sb.append(tm2TaioubunruiNm);
        sb.append(", KsouchiRid = ");
        sb.append(ksouchiRid);
        sb.append(", SitenCd = ");
        sb.append(sitenCd);
        sb.append(", EigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", ScCd = ");
        sb.append(scCd);
        sb.append(", BillId = ");
        sb.append(billId);
        sb.append(", FloorCd = ");
        sb.append(floorCd);
        sb.append(", SisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", SisnjghbCd = ");
        sb.append(sisnjghbCd);
        sb.append(", SisnjgbuCd = ");
        sb.append(sisnjgbuCd);
        sb.append(", SisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", UnitSu = ");
        sb.append(unitSu);
        sb.append(", SinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", SitenRid = ");
        sb.append(sitenRid);
        sb.append(", EigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", ScRid = ");
        sb.append(scRid);
        sb.append(", FloorNm = ");
        sb.append(floorNm);
        sb.append(", SisnkaiRid = ");
        sb.append(sisnkaiRid);
        sb.append(", SisnjgshRid = ");
        sb.append(sisnjgshRid);
        sb.append(", BillRid = ");
        sb.append(billRid);
        sb.append(", BlrankCd = ");
        sb.append(blrankCd);
        sb.append(", SisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        //v3_2-35 追加開始
        sb.append(", sisnkaiBillCd = ");
        sb.append(sisnkaiBillCd);
        //v3_2-35 追加終了
        return sb.toString();
    }
}

/*
 * $Log: TimeThrhldAlarmSelectBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

