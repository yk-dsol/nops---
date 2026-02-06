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
public final class ReqSupportInfoEntryChg extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqSupportInfoEntryChg.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ログインユーザ（ユーザ区分）です。
     */
    private String userKbn;

    /**
     * ログインユーザ(ブロック支店ＣＤ）です。
     */
    private String haSitenCd;

    /**
     * 対応情報要求種別ＣＤです。
     */
    private String reqSbtCd;

    /**
     * 対応基本ＩＤです。
     */
    private String taiouId;

    /**
     * 情報区分ＣＤです。
     */
    private String johoKbnCd;

    /**
     * 情報種別ＣＤです。
     */
    private String johoSbtCd;

    /**
     * 対応優先ＣＤです。
     */
    private String taiouYusenCd;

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
     * 対応装置名称です。
     */
    private String taiouSotNm;

    /**
     * 装置名称（個別）です。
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
     * 発生日時です。
     */
    private String hatuDt;

    /**
     * 復旧日時です。
     */
    private String hukuDt;

    /**
     * ＳＣ引継ぎフラグです。
     */
    private String scHikitugiFlg;

    /**
     * 停電原因です。
     */
    private String tidenGeinCd;

    /**
     * 集計区分です。
     */
    private String syukeiKbn;

    /**
     * 記事です。
     */
    private String kiji;

    /**
     * メーカ公開（情報数）です。
     */
    private String makerKoukaiInfoNum;

    /**
     * メーカ公開（区分フラグ）です。
     */
    private String[] addDeleteMakerFlg;

    /**
     * メーカ公開（メーカ名ＣＤ）です。
     */
    private String[] makerCd;

    /**
     * メーカ公開（メーカ名称）です。
     */
    private String[] makerNm;

    /**
     * ＦＤＣ（情報数）です。
     */
    private String fdcInfoNum;

    /**
     * ＦＤＣ（区分フラグ）です。
     */
    private String[] addDeleteKosyoFlg;

    /**
     * ＦＤＣ（ＦＤＣ番号）です。
     */
    private String[] fdcNo;

    /**
     * ＦＤＣ（SOPHIA故障カードID）です。
     */
    private String[] sophiaCardNo;

    /**
     * ＦＤＣ（故障カードID）です。
     */
    private String[] fdcId;

    /**
     * 対応発行者（会社名）です。
     */
    private String taiouHakkouKnm;

    /**
     * 対応発行者（部署名）です。
     */
    private String taiouHakkouBmn;

    /**
     * 対応発行者（担当者名）です。
     */
    private String taiouHakkouNm;

    /**
     * 対応完了者（会社名）です。
     */
    private String taiouEndKnm;

    /**
     * 対応完了者（部署名）です。
     */
    private String taiouEndBnm;

    /**
     * 対応完了者（担当者名）です。
     */
    private String taiouEndNm;

    /**
     * <p>[概 要] ログインユーザ（ユーザ区分）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ログインユーザ（ユーザ区分）
     */
    public void setUserKbn(String value) {
        userKbn = value;
    }

    /**
     * <p>[概 要] ログインユーザ(ブロック支店ＣＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ログインユーザ(ブロック支店ＣＤ）
     */
    public void setHaSitenCd(String value) {
        haSitenCd = value;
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
     * <p>[概 要] 情報区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 情報区分ＣＤ
     */
    public void setJohoKbnCd(String value) {
        johoKbnCd = value;
    }

    /**
     * <p>[概 要] 情報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 情報種別ＣＤ
     */
    public void setJohoSbtCd(String value) {
        johoSbtCd = value;
    }

    /**
     * <p>[概 要] 対応優先ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応優先ＣＤ
     */
    public void setTaiouYusenCd(String value) {
        taiouYusenCd = value;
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
     * <p>[概 要] 対応装置名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応装置名称
     */
    public void setTaiouSotNm(String value) {
        taiouSotNm = value;
    }

    /**
     * <p>[概 要] 装置名称（個別）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 装置名称（個別）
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
     * <p>[概 要] 発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 発生日時
     */
    public void setHatuDt(String value) {
        hatuDt = value;
    }

    /**
     * <p>[概 要] 復旧日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 復旧日時
     */
    public void setHukuDt(String value) {
        hukuDt = value;
    }

    /**
     * <p>[概 要] ＳＣ引継ぎフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＳＣ引継ぎフラグ
     */
    public void setScHikitugiFlg(String value) {
        scHikitugiFlg = value;
    }

    /**
     * <p>[概 要] 停電原因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 停電原因
     */
    public void setTidenGeinCd(String value) {
        tidenGeinCd = value;
    }

    /**
     * <p>[概 要] 集計区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 集計区分
     */
    public void setSyukeiKbn(String value) {
        syukeiKbn = value;
    }

    /**
     * <p>[概 要] 記事を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 記事
     */
    public void setKiji(String value) {
        kiji = value;
    }

    /**
     * <p>[概 要] メーカ公開（情報数）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メーカ公開（情報数）
     */
    public void setMakerKoukaiInfoNum(String value) {
        makerKoukaiInfoNum = value;
    }

    /**
     * <p>[概 要] メーカ公開（区分フラグ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メーカ公開（区分フラグ）
     */
    public void setAddDeleteMakerFlg(String[] value) {
        addDeleteMakerFlg = value;
    }

    /**
     * <p>[概 要] メーカ公開（メーカ名ＣＤ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メーカ公開（メーカ名ＣＤ）
     */
    public void setMakerCd(String[] value) {
        makerCd = value;
    }

    /**
     * <p>[概 要] メーカ公開（メーカ名称）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value メーカ公開（メーカ名称）
     */
    public void setMakerNm(String[] value) {
        makerNm = value;
    }

    /**
     * <p>[概 要] ＦＤＣ（情報数）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＦＤＣ（情報数）
     */
    public void setFdcInfoNum(String value) {
        fdcInfoNum = value;
    }

    /**
     * <p>[概 要] ＦＤＣ（区分フラグ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＦＤＣ（区分フラグ）
     */
    public void setAddDeleteKosyoFlg(String[] value) {
        addDeleteKosyoFlg = value;
    }

    /**
     * <p>[概 要] ＦＤＣ（ＦＤＣ番号）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＦＤＣ（ＦＤＣ番号）
     */
    public void setFdcNo(String[] value) {
        fdcNo = value;
    }

    /**
     * <p>[概 要] ＦＤＣ（SOPHIA故障カードID）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＦＤＣ（SOPHIA故障カードID）
     */
    public void setSophiaCardNo(String[] value) {
        sophiaCardNo = value;
    }

    /**
     * <p>[概 要] ＦＤＣ（故障カードID）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value ＦＤＣ（故障カードID）
     */
    public void setFdcId(String[] value) {
        fdcId = value;
    }

    /**
     * <p>[概 要] 対応発行者（会社名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応発行者（会社名）
     */
    public void setTaiouHakkouKnm(String value) {
        taiouHakkouKnm = value;
    }

    /**
     * <p>[概 要] 対応発行者（部署名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応発行者（部署名）
     */
    public void setTaiouHakkouBmn(String value) {
        taiouHakkouBmn = value;
    }

    /**
     * <p>[概 要] 対応発行者（担当者名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応発行者（担当者名）
     */
    public void setTaiouHakkouNm(String value) {
        taiouHakkouNm = value;
    }

    /**
     * <p>[概 要] 対応完了者（会社名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応完了者（会社名）
     */
    public void setTaiouEndKnm(String value) {
        taiouEndKnm = value;
    }

    /**
     * <p>[概 要] 対応完了者（部署名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応完了者（部署名）
     */
    public void setTaiouEndBnm(String value) {
        taiouEndBnm = value;
    }

    /**
     * <p>[概 要] 対応完了者（担当者名）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応完了者（担当者名）
     */
    public void setTaiouEndNm(String value) {
        taiouEndNm = value;
    }

    /**
     * <p>[概 要] ログインユーザ（ユーザ区分）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログインユーザ（ユーザ区分）
     */
    public String getUserKbn() {
        return userKbn;
    }

    /**
     * <p>[概 要] ログインユーザ(ブロック支店ＣＤ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログインユーザ(ブロック支店ＣＤ）
     */
    public String getHaSitenCd() {
        return haSitenCd;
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
     * <p>[概 要] 情報区分ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分ＣＤ
     */
    public String getJohoKbnCd() {
        return johoKbnCd;
    }

    /**
     * <p>[概 要] 情報種別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別ＣＤ
     */
    public String getJohoSbtCd() {
        return johoSbtCd;
    }

    /**
     * <p>[概 要] 対応優先ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応優先ＣＤ
     */
    public String getTaiouYusenCd() {
        return taiouYusenCd;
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
     * <p>[概 要] 対応装置名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応装置名称
     */
    public String getTaiouSotNm() {
        return taiouSotNm;
    }

    /**
     * <p>[概 要] 装置名称（個別）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置名称（個別）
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
     * <p>[概 要] 発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時
     */
    public String getHatuDt() {
        return hatuDt;
    }

    /**
     * <p>[概 要] 復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時
     */
    public String getHukuDt() {
        return hukuDt;
    }

    /**
     * <p>[概 要] ＳＣ引継ぎフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＳＣ引継ぎフラグ
     */
    public String getScHikitugiFlg() {
        return scHikitugiFlg;
    }

    /**
     * <p>[概 要] 停電原因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因
     */
    public String getTidenGeinCd() {
        return tidenGeinCd;
    }

    /**
     * <p>[概 要] 集計区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 集計区分
     */
    public String getSyukeiKbn() {
        return syukeiKbn;
    }

    /**
     * <p>[概 要] 記事を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事
     */
    public String getKiji() {
        return kiji;
    }

    /**
     * <p>[概 要] メーカ公開（情報数）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開（情報数）
     */
    public String getMakerKoukaiInfoNum() {
        return makerKoukaiInfoNum;
    }

    /**
     * <p>[概 要] メーカ公開（区分フラグ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開（区分フラグ）
     */
    public String[] getAddDeleteMakerFlg() {
        return addDeleteMakerFlg;
    }

    /**
     * <p>[概 要] メーカ公開（メーカ名ＣＤ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開（メーカ名ＣＤ）
     */
    public String[] getMakerCd() {
        return makerCd;
    }

    /**
     * <p>[概 要] メーカ公開（メーカ名称）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開（メーカ名称）
     */
    public String[] getMakerNm() {
        return makerNm;
    }

    /**
     * <p>[概 要] ＦＤＣ（情報数）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣ（情報数）
     */
    public String getFdcInfoNum() {
        return fdcInfoNum;
    }

    /**
     * <p>[概 要] ＦＤＣ（区分フラグ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣ（区分フラグ）
     */
    public String[] getAddDeleteKosyoFlg() {
        return addDeleteKosyoFlg;
    }

    /**
     * <p>[概 要] ＦＤＣ（ＦＤＣ番号）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣ（ＦＤＣ番号）
     */
    public String[] getFdcNo() {
        return fdcNo;
    }

    /**
     * <p>[概 要] ＦＤＣ（SOPHIA故障カードID）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣ（SOPHIA故障カードID）
     */
    public String[] getSophiaCardNo() {
        return sophiaCardNo;
    }

    /**
     * <p>[概 要] ＦＤＣ（故障カードID）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣ（故障カードID）
     */
    public String[] getFdcId() {
        return fdcId;
    }

    /**
     * <p>[概 要] 対応発行者（会社名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行者（会社名）
     */
    public String getTaiouHakkouKnm() {
        return taiouHakkouKnm;
    }

    /**
     * <p>[概 要] 対応発行者（部署名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行者（部署名）
     */
    public String getTaiouHakkouBmn() {
        return taiouHakkouBmn;
    }

    /**
     * <p>[概 要] 対応発行者（担当者名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応発行者（担当者名）
     */
    public String getTaiouHakkouNm() {
        return taiouHakkouNm;
    }

    /**
     * <p>[概 要] 対応完了者（会社名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応完了者（会社名）
     */
    public String getTaiouEndKnm() {
        return taiouEndKnm;
    }

    /**
     * <p>[概 要] 対応完了者（部署名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応完了者（部署名）
     */
    public String getTaiouEndBnm() {
        return taiouEndBnm;
    }

    /**
     * <p>[概 要] 対応完了者（担当者名）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応完了者（担当者名）
     */
    public String getTaiouEndNm() {
        return taiouEndNm;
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
        sb.append(", userKbn = ");
        sb.append(userKbn);
        sb.append(", haSitenCd = ");
        sb.append(haSitenCd);
        sb.append(", reqSbtCd = ");
        sb.append(reqSbtCd);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", johoKbnCd = ");
        sb.append(johoKbnCd);
        sb.append(", johoSbtCd = ");
        sb.append(johoSbtCd);
        sb.append(", taiouYusenCd = ");
        sb.append(taiouYusenCd);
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
        sb.append(", keihouSbtCd = ");
        sb.append(keihouSbtCd);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", taiouBunruiCd = ");
        sb.append(taiouBunruiCd);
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
        sb.append(", hukuDt = ");
        sb.append(hukuDt);
        sb.append(", scHikitugiFlg = ");
        sb.append(scHikitugiFlg);
        sb.append(", tidenGeinCd = ");
        sb.append(tidenGeinCd);
        sb.append(", syukeiKbn = ");
        sb.append(syukeiKbn);
        sb.append(", kiji = ");
        sb.append(kiji);
        sb.append(", makerKoukaiInfoNum = ");
        sb.append(makerKoukaiInfoNum);
        sb.append(", addDeleteMakerFlg = ");
        sb.append(addDeleteMakerFlg);
        sb.append(", makerCd = ");
        sb.append(makerCd);
        sb.append(", makerNm = ");
        sb.append(makerNm);
        sb.append(", fdcInfoNum = ");
        sb.append(fdcInfoNum);
        sb.append(", addDeleteKosyoFlg = ");
        sb.append(addDeleteKosyoFlg);
        sb.append(", fdcNo = ");
        sb.append(fdcNo);
        sb.append(", sophiaCardNo = ");
        sb.append(sophiaCardNo);
        sb.append(", fdcId = ");
        sb.append(fdcId);
        sb.append(", taiouHakkouKnm = ");
        sb.append(taiouHakkouKnm);
        sb.append(", taiouHakkouBmn = ");
        sb.append(taiouHakkouBmn);
        sb.append(", taiouHakkouNm = ");
        sb.append(taiouHakkouNm);
        sb.append(", taiouEndKnm = ");
        sb.append(taiouEndKnm);
        sb.append(", taiouEndBnm = ");
        sb.append(taiouEndBnm);
        sb.append(", taiouEndNm = ");
        sb.append(taiouEndNm);

        return new String(sb);

    }

}

/*
 * $Log: ReqSupportInfoEntryChg.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
