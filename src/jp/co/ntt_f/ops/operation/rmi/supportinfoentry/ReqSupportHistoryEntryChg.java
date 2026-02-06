package jp.co.ntt_f.ops.operation.rmi.supportinfoentry;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;

/**
 * <p>[概 要] 対応基本情報登録／変更要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public final class ReqSupportHistoryEntryChg extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqSupportHistoryEntryChg.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ログインユーザ（ユーザ区分）です。
     */
    private String updateUserKbn;

    /**
     * ログインユーザ(ブロック支店ＣＤ）です。
     */
    private String updateUserSitenCd;

    /**
     * 対応情報要求種別ＣＤです。
     */
    private String reqSbtCd;

    /**
     * 対応基本ＩＤです。
     */
    private String taiouId;

    /**
     * 対応履歴ＩＤです。
     */
    private String taiouRid;

    /**
     * 対応区分ＣＤです。
     */
    private String taiouKbnCd;

    /**
     * ブロック支店ＣＤです。
     */
    private String sitenCd;

    /**
     * 県域支店ＣＤです。
     */
    private String eigyoCd;

    /**
     * サービスセンタＣＤです。
     */
    private String scCd;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * ビル名称です。
     */
    private String billNm;

    /**
     * 設置フロアＣＤです。
     */
    private String floorCd;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId;

    /**
     * 監視装置名称（共有）です。
     */
    private String taiouSotNm;

    /**
     * 監視装置名称（個別）です。
     */
    private String sotNm2;

    /**
     * 号器です。
     */
    private String goki;

    /**
     * 警報ＩＤです。
     */
    private String keihoId;

    /**
     * 連絡・情報配信履歴ＩＤです。
     */
    private String renHaisnSId;

    /**
     * 遠隔制御設定ＩＤです。
     */
    private String enkseId;

    /**
     * ＭＡＣＳ空調遠隔制御設定ＩＤです。
     */
    private String macsSeigyosId;

    /**
     * 警報種別ＣＤです。
     */
    private String keihouSbtCd;

    /**
     * 警報内容ＣＤです。
     */
    private String keihouCd;

    /**
     * 警報内容名称です。
     */
    private String keihouNm;

    /**
     * 対応分類ＣＤです。
     */
    private String taiouBunruiCd;

    /**
     * 発生復旧フラグです。
     */
    private String heHuFlg;

    /**
     * 資産管理会社ＣＤです。
     */
    private String sisnKaiCd;

    /**
     * 資産管理会社名称です。
     */
    private String sisnKaiNm;

    /**
     * 資産管理事業所ＣＤです。
     */
    private String sisnJgshCd;

    /**
     * 資産管理事業所名称です。
     */
    private String sisnJgshNm;

    /**
     * 対応日時です。
     */
    private String hatuDt;

    /**
     * 対応元（会社名）です。
     */
    private String taiouCompNm;

    /**
     * 対応元（部署名）です。
     */
    private String taiouBumnNm;

    /**
     * 対応元（担当者名）です。
     */
    private String taiouTantoNm;

    /**
     * 連絡方向フラグです。
     */
    private String renrakuDomFlg;

    /**
     * 連絡手段CDです。
     */
    private String soshinCd;

    /**
     * 連絡結果CDです。
     */
    private String publishResultCd;

    /**
     * ＮＧ要因です。
     */
    private String ngYouin;

    /**
     * 対応先（会社名）です。
     */
    private String taiouAheadCompNm;

    /**
     * 対応先（部署名）です。
     */
    private String taiouAheadBumnNm;

    /**
     * 対応先（担当者名）です。
     */
    private String taiouAheadTantoNm;

    /**
     * 対応先（連絡番号）です。
     */
    private String taiouAheadContactPersonNo;

    /**
     * 対応内容です。
     */
    private String taiouNaiyo;

    /**
     * 関連ファイル（情報数）です。
     */
    private String taiouTenpInfoNum;

    /**
     * 追加削除フラグです。
     */
    private String[] addDeleteFlg;

    /**
     * 関連ファイル名です。
     */
    private String[] taiouTenpNm;

    /**
     * オブジェクト本体です。
     */
    private byte[][] mainBodyOfObject;

    /**
     * 関連ファイルＩＤです。
     */
    private String[] taiouTenpRid;

    /**
     * <p>[概 要] ログインユーザ（ユーザ区分）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ログインユーザ（ユーザ区分）
     */
    public void setUpdateUserKbn(String value) {
        updateUserKbn = value;
    }

    /**
     * <p>[概 要] ログインユーザ(ブロック支店ＣＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ログインユーザ(ブロック支店ＣＤ）
     */
    public void setUpdateUserSitenCd(String value) {
        updateUserSitenCd = value;
    }

    /**
     * <p>[概 要] 対応情報要求種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応情報要求種別ＣＤ
     */
    public void setReqSbtCd(String value) {
        reqSbtCd = value;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応基本ＩＤ
     */
    public void setTaiouId(String value) {
        taiouId = value;
    }

    /**
     * <p>[概 要] 対応履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応履歴ＩＤ
     */
    public void setTaiouRid(String value) {
        taiouRid = value;
    }

    /**
     * <p>[概 要] 対応区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応区分ＣＤ
     */
    public void setTaiouKbnCd(String value) {
        taiouKbnCd = value;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ブロック支店ＣＤ
     */
    public void setSitenCd(String value) {
        sitenCd = value;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 県域支店ＣＤ
     */
    public void setEigyoCd(String value) {
        eigyoCd = value;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value サービスセンタＣＤ
     */
    public void setScCd(String value) {
        scCd = value;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ビルＩＤ
     */
    public void setBillId(String value) {
        billId = value;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ビル名称
     */
    public void setBillNm(String value) {
        billNm = value;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 設置フロアＣＤ
     */
    public void setFloorCd(String value) {
        floorCd = value;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 設置フロア名称
     */
    public void setFloorNm(String value) {
        floorNm = value;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 監視装置ＩＤ
     */
    public void setSotiId(String value) {
        sotiId = value;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 監視装置名称（共有）
     */
    public void setTaiouSotNm(String value) {
        taiouSotNm = value;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 監視装置名称（個別）
     */
    public void setSotNm2(String value) {
        sotNm2 = value;
    }

    /**
     * <p>[概 要] 号器を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 号器
     */
    public void setGoki(String value) {
        goki = value;
    }

    /**
     * <p>[概 要] 警報ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報ＩＤ
     */
    public void setKeihoId(String value) {
        keihoId = value;
    }

    /**
     * <p>[概 要] 連絡・情報配信詳細ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 連絡・情報配信詳細ＩＤ
     */
    public void setRenHaisnSId(String value) {
        renHaisnSId = value;
    }

    /**
     * <p>[概 要] 遠隔制御設定ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 遠隔制御設定ＩＤ
     */
    public void setEnkseId(String value) {
        enkseId = value;
    }

    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御設定ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＭＡＣＳ空調遠隔制御設定ＩＤ
     */
    public void setMacsSeigyosId(String value) {
        macsSeigyosId = value;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報種別ＣＤ
     */
    public void setKeihouSbtCd(String value) {
        keihouSbtCd = value;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報内容ＣＤ
     */
    public void setKeihouCd(String value) {
        keihouCd = value;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 警報内容名称
     */
    public void setKeihouNm(String value) {
        keihouNm = value;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応分類ＣＤ
     */
    public void setTaiouBunruiCd(String value) {
        taiouBunruiCd = value;
    }

    /**
     * <p>[概 要] 発生復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 発生復旧フラグ
     */
    public void setHeHuFlg(String value) {
        heHuFlg = value;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理会社ＣＤ
     */
    public void setSisnKaiCd(String value) {
        sisnKaiCd = value;
    }

    /**
     * <p>[概 要] 資産管理会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理会社名称
     */
    public void setSisnKaiNm(String value) {
        sisnKaiNm = value;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理事業所ＣＤ
     */
    public void setSisnJgshCd(String value) {
        sisnJgshCd = value;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 資産管理事業所名称
     */
    public void setSisnJgshNm(String value) {
        sisnJgshNm = value;
    }

    /**
     * <p>[概 要] 対応日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応日時
     */
    public void setHatuDt(String value) {
        hatuDt = value;
    }

    /**
     * <p>[概 要] 対応元（会社名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応元（会社名）
     */
    public void setTaiouCompNm(String value) {
        taiouCompNm = value;
    }

    /**
     * <p>[概 要] 対応元（部署名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応元（部署名）
     */
    public void setTaiouBumnNm(String value) {
        taiouBumnNm = value;
    }

    /**
     * <p>[概 要] 対応元（担当者名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応元（担当者名）
     */
    public void setTaiouTantoNm(String value) {
        taiouTantoNm = value;
    }

    /**
     * <p>[概 要] 連絡方向フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 連絡方向フラグ
     */
    public void setRenrakuDomFlg(String value) {
        renrakuDomFlg = value;
    }

    /**
     * <p>[概 要] 連絡手段ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 連絡手段ＣＤ
     */
    public void setSoshinCd(String value) {
        soshinCd = value;
    }

    /**
     * <p>[概 要] 連絡結果ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 連絡結果ＣＤ
     */
    public void setPublishResultCd(String value) {
        publishResultCd = value;
    }

    /**
     * <p>[概 要] ＮＧ要因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＮＧ要因
     */
    public void setNgYouin(String value) {
        ngYouin = value;
    }

    /**
     * <p>[概 要] 対応先（会社名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応先（会社名）
     */
    public void setTaiouAheadCompNm(String value) {
        taiouAheadCompNm = value;
    }

    /**
     * <p>[概 要] 対応先（部署名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応先（部署名）
     */
    public void setTaiouAheadBumnNm(String value) {
        taiouAheadBumnNm = value;
    }

    /**
     * <p>[概 要] 対応先（担当者名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応先（担当者名）
     */
    public void setTaiouAheadTantoNm(String value) {
        taiouAheadTantoNm = value;
    }

    /**
     * <p>[概 要] 対応先（連絡番号）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応先（連絡番号）
     */
    public void setTaiouAheadContactPersonNo(String value) {
        taiouAheadContactPersonNo = value;
    }

    /**
     * <p>[概 要] 対応内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応内容
     */
    public void setTaiouNaiyo(String value) {
        taiouNaiyo = value;
    }

    /**
     * <p>[概 要] 関連ファイル（情報数）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 関連ファイル（情報数）
     */
    public void setTaiouTenpInfoNum(String value) {
        taiouTenpInfoNum = value;
    }

    /**
     * <p>[概 要] ログインユーザ（ユーザ区分）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログインユーザ（ユーザ区分）
     */
    public String getUpdateUserKbn() {
        return updateUserKbn;
    }

    /**
     * <p>[概 要] ログインユーザ(ブロック支店ＣＤ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログインユーザ(ブロック支店ＣＤ）
     */
    public String getUpdateUserSitenCd() {
        return updateUserSitenCd;
    }

    /**
     * <p>[概 要] 対応情報要求種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応情報要求種別ＣＤ
     */
    public String getReqSbtCd() {
        return reqSbtCd;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public String getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応履歴ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ＩＤ
     */
    public String getTaiouRid() {
        return taiouRid;
    }

    /**
     * <p>[概 要] 対応区分ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応区分ＣＤ
     */
    public String getTaiouKbnCd() {
        return taiouKbnCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ
     */
    public String getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ
     */
    public String getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ
     */
    public String getScCd() {
        return scCd;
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
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設置フロアＣＤ
     */
    public String getFloorCd() {
        return floorCd;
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
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置名称（共有）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（共有）
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    /**
     * <p>[概 要] 監視装置名称（個別）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置名称（個別）
     */
    public String getSotNm2() {
        return sotNm2;
    }

    /**
     * <p>[概 要] 号器を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 号器
     */
    public String getGoki() {
        return goki;
    }

    /**
     * <p>[概 要] 警報ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ＩＤ
     */
    public String getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 連絡・情報配信履歴ＩＤです。を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・情報配信詳細ＩＤ
     */
    public String getRenHaisnSId() {
        return renHaisnSId;
    }

    /**
     * <p>[概 要] 遠隔制御設定ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ＩＤ
     */
    public String getEnkseId() {
        return enkseId;
    }

    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御設定ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＭＡＣＳ空調遠隔制御設定ＩＤ
     */
    public String getMacsSeigyosId() {
        return macsSeigyosId;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ＣＤ
     */
    public String getKeihouSbtCd() {
        return keihouSbtCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ＣＤ
     */
    public String getKeihouCd() {
        return keihouCd;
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
     * <p>[概 要] 対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public String getTaiouBunruiCd() {
        return taiouBunruiCd;
    }

    /**
     * <p>[概 要] 発生復旧フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生復旧フラグ
     */
    public String getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社ＣＤ
     */
    public String getSisnKaiCd() {
        return sisnKaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社名称
     */
    public String getSisnKaiNm() {
        return sisnKaiNm;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ＣＤ
     */
    public String getSisnJgshCd() {
        return sisnJgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所名称
     */
    public String getSisnJgshNm() {
        return sisnJgshNm;
    }

    /**
     * <p>[概 要] 対応日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応日時
     */
    public String getHatuDt() {
        return hatuDt;
    }

    /**
     * <p>[概 要] 対応元（会社名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元（会社名）
     */
    public String getTaiouCompNm() {
        return taiouCompNm;
    }

    /**
     * <p>[概 要] 対応元（部署名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元（部署名）
     */
    public String getTaiouBumnNm() {
        return taiouBumnNm;
    }

    /**
     * <p>[概 要] 対応元（担当者名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元（担当者名）
     */
    public String getTaiouTantoNm() {
        return taiouTantoNm;
    }

    /**
     * <p>[概 要] 連絡方向フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡方向フラグ
     */
    public String getRenrakuDomFlg() {
        return renrakuDomFlg;
    }

    /**
     * <p>[概 要] 連絡手段CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡手段CD
     */
    public String getSoshinCd() {
        return soshinCd;
    }

    /**
     * <p>[概 要] 連絡結果CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果CD
     */
    public String getPublishResultCd() {
        return publishResultCd;
    }

    /**
     * <p>[概 要] ＮＧ要因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＧ要因
     */
    public String getNgYouin() {
        return ngYouin;
    }

    /**
     * <p>[概 要] 対応先（会社名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先（会社名）
     */
    public String getTaiouAheadCompNm() {
        return taiouAheadCompNm;
    }

    /**
     * <p>[概 要] 対応先（部署名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先（部署名）
     */
    public String getTaiouAheadBumnNm() {
        return taiouAheadBumnNm;
    }

    /**
     * <p>[概 要] 対応先（担当者名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先（担当者名）
     */
    public String getTaiouAheadTantoNm() {
        return taiouAheadTantoNm;
    }

    /**
     * <p>[概 要] 対応先（連絡番号）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先（連絡番号）
     */
    public String getTaiouAheadContactPersonNo() {
        return taiouAheadContactPersonNo;
    }

    /**
     * <p>[概 要] 対応内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応内容
     */
    public String getTaiouNaiyo() {
        return taiouNaiyo;
    }

    /**
     * <p>[概 要] 関連ファイル（情報数）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル（情報数）
     */
    public String getTaiouTenpInfoNum() {
        return taiouTenpInfoNum;
    }

    /**
     * <p>[概 要] 追加削除フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 追加削除フラグ
     */
    public void setAddDeleteFlg(String[] value) {
        addDeleteFlg = value;
    }

    /**
     * <p>[概 要] 追加削除フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 追加削除フラグ
     */
    public String[] getAddDeleteFlg() {
        return addDeleteFlg;
    }

    /**
     * <p>[概 要] 関連ファイル名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 関連ファイル名
     */
    public void setTaiouTenpNm(String[] value) {
        taiouTenpNm = value;
    }

    /**
     * <p>[概 要] 関連ファイル名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル名
     */
    public String[] getTaiouTenpNm() {
        return taiouTenpNm;
    }

    /**
     * <p>[概 要] オブジェクト本体を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value オブジェクト本体
     */
    public void setMainBodyOfObject(byte[][] value) {
        mainBodyOfObject = value;
    }

    /**
     * <p>[概 要] オブジェクト本体を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクト本体
     */
    public byte[][] getMainBodyOfObject() {
        return mainBodyOfObject;
    }

    /**
     * <p>[概 要] 関連ファイルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 関連ファイルＩＤ
     */
    public void setTaiouTenpRid(String[] value) {
        taiouTenpRid = value;
    }

    /**
     * <p>[概 要] 関連ファイルＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイルＩＤ
     */
    public String[] getTaiouTenpRid() {
        return taiouTenpRid;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", updateUserKbn = ");
        sb.append(updateUserKbn);
        sb.append(", updateUserSitenCd = ");
        sb.append(updateUserSitenCd);
        sb.append(", reqSbtCd = ");
        sb.append(reqSbtCd);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", taiouRid = ");
        sb.append(taiouRid);
        sb.append(", taiouKbnCd = ");
        sb.append(taiouKbnCd);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", taiouSotNm = ");
        sb.append(taiouSotNm);
        sb.append(", sotNm2 = ");
        sb.append(sotNm2);
        sb.append(", goki = ");
        sb.append(goki);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", renHaisnSId = ");
        sb.append(renHaisnSId);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", macsSeigyosId = ");
        sb.append(macsSeigyosId);
        sb.append(", keihouSbtCd = ");
        sb.append(keihouSbtCd);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", taiouBunruiCd = ");
        sb.append(taiouBunruiCd);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", sisnKaiCd = ");
        sb.append(sisnKaiCd);
        sb.append(", sisnKaiNm = ");
        sb.append(sisnKaiNm);
        sb.append(", sisnJgshCd = ");
        sb.append(sisnJgshCd);
        sb.append(", sisnJgshNm = ");
        sb.append(sisnJgshNm);
        sb.append(", hatuDt = ");
        sb.append(hatuDt);
        sb.append(", taiouCompNm = ");
        sb.append(taiouCompNm);
        sb.append(", taiouBumnNm = ");
        sb.append(taiouBumnNm);
        sb.append(", taiouTantoNm = ");
        sb.append(taiouTantoNm);
        sb.append(", renrakuDomFlg = ");
        sb.append(renrakuDomFlg);
        sb.append(", soshinCd = ");
        sb.append(soshinCd);
        sb.append(", publishResultCd = ");
        sb.append(publishResultCd);
        sb.append(", ngYouin = ");
        sb.append(ngYouin);
        sb.append(", taiouAheadCompNm = ");
        sb.append(taiouAheadCompNm);
        sb.append(", taiouAheadBumnNm = ");
        sb.append(taiouAheadBumnNm);
        sb.append(", taiouAheadTantoNm = ");
        sb.append(taiouAheadTantoNm);
        sb.append(", taiouAheadContactPersonNo = ");
        sb.append(taiouAheadContactPersonNo);
        sb.append(", taiouNaiyo = ");
        sb.append(taiouNaiyo);
        sb.append(", taiouTenpInfoNum = ");
        sb.append(taiouTenpInfoNum);
        sb.append(", addDeleteFlg = ");
        sb.append(addDeleteFlg);
        sb.append(", taiouTenpNm = ");
        sb.append(taiouTenpNm);
        sb.append(", mainBodyOfObject = ");
        sb.append(mainBodyOfObject);
        sb.append(", taiouTenpRid = ");
        sb.append(taiouTenpRid);

        return new String(sb);

    }

}

/*
 * $Log: ReqSupportHistoryEntryChg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
