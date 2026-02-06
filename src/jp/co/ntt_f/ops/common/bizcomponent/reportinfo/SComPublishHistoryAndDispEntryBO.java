package jp.co.ntt_f.ops.common.bizcomponent.reportinfo;

import java.sql.Timestamp;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 連絡先表示管理・連絡情報配信履歴/関連ファイルテーブル登録時のリクエストBOです。</p>
 * <p>[詳 細] 検索条件を保持します。
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 */
public class SComPublishHistoryAndDispEntryBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComPublishHistoryAndDispEntryBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応基本IDです。
     */
    private String taioukihonID = null;

    /**
     * 連絡先IDです。
     */
    private String renrakusakiID = null;

    /**
     * 連絡先区分です。
     */
    private String renrakusakiKubun = null;

    /**
     * メーカ名CDです。
     */
    private String makerNmCD = null;

    /**
     * メーカ連絡先CDです。
     */
    private String makerRenCD  = null;

    /**
     * 連絡情報配信履歴IDです。
     */
    private String renrakuJyouhouHaisinRID = null;

    /**
     * 連絡・情報配信識別ＣＤです。
     */
    private String renrakujyouhouHaisinCD = null;

    /**
     * 自動／手動区分ＣＤです。
     */
    private String jidouSyudouCD  = null;

    /**
     * 実行者会社名称です。
     */
    private String jikkousyaKaisyaNm  = null;

    /**
     * 実行者部署名称です。
     */
    private String jikkousyaBsyoNm  = null;

    /**
     * 実行者名称です。
     */
    private String jikkousyaNm  = null;

    /**
     * ユーザ区分名称です。
     */
    private String userKbnNm = null;

    /**
     * 対応元会社名称です。
     */
    private String taiouKNm = null;

    /**
     * 対応元担当者名称です。
     */
    private String taioumotoNm = null;

    /**
     * 対応元部署です。
     */
    private String taiouBS = null;

    /**
     * 連絡先会社名称です。
     */
    private String renrakusakiKNm = null;

    /**
     * 連絡先部署です。
     */
    private String renrakusakiBS = null;

    /**
     * 連絡相手名称です。
     */
    private String renrakuAiteNm = null;

    /**
     * 送信手段CDです。
     */
    private String sousinCD = null;

    /**
     * 連絡先です。
     */
    private String renrakusaki = null;

    /**
     * 連絡日時です。
     */
    private Timestamp renrakuNitiji = null;

    /**
     * 連絡結果です。
     */
    private String renrakuKekka = null;

    /**
     * 連絡内容です。
     */
    private String renrakuNaiyou = null;

    /**
     * NG要因です。
     */
    private String nGyouin = null;

    /**
     * メール受領確認日時です。
     */
    private Timestamp audiJryoDt = null;

    /**
     * 警報IDです。
     */
    private String keihouID = null;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public SComPublishHistoryAndDispEntryBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComPublishHistoryAndDispEntryBO() {
        super();
    }

    /**
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public String getTaiouId() {
        return this.taioukihonID;
    }
    /**
     * <p>[概 要] 対応基本ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ＩＤ
     */
    public void setTaiouId(Long newTaiouId) {
        this.taioukihonID = String.valueOf(newTaiouId);
    }

    /**
     * <p>[概 要] 連絡先ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先ID
     */
    public String getRenrakusakiID() {
        return this.renrakusakiID;
    }

    /**
     * <p>[概 要] 連絡先ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakusakiID  連絡先ID
     */
    public void setRenrakusakiID(String newRenrakusakiID) {
        this.renrakusakiID = newRenrakusakiID;
    }

    /**
     * <p>[概 要] 連絡結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果
     */
    public String getRenrakuKekka() {
        return this.renrakuKekka;
    }

    /**
     * <p>[概 要] 連絡結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKekka 連絡結果
     */
    public void setRenrakuKekka(int newRenrakuKekka) {
        this.renrakuKekka = String.valueOf(newRenrakuKekka);
    }

    /**
     * <p>[概 要] 連絡日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡日時
     */
    public Timestamp getRenrakuNitiji() {
        return this.renrakuNitiji;
    }

    /**
     * <p>[概 要] 連絡日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNitiji 連絡日時
     */
    public void setRenrakuNitiji(Timestamp newRenrakuNitiji) {
        this.renrakuNitiji = newRenrakuNitiji;
    }

    /**
     * <p>[概 要] 連絡相手名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡相手名
     */
    public String getRenrakuAiteNm() {
        return this.renrakuAiteNm;
    }

    /**
     * <p>[概 要] 連絡相手名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuAiteNm 連絡相手名
     */
    public void setRenrakuAiteNm(String newRenrakuAiteNm) {
        this.renrakuAiteNm = newRenrakuAiteNm;
    }

    /**
     * <p>[概 要] 対応者名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応者名称
     */
    public String getTaioumotoNm() {
        return this.taioumotoNm;
    }

    /**
     * <p>[概 要] 対応者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNm 対応者名称
     */
    public void setTaioumotoNm(String newTaiouNm) {
        this.taioumotoNm = newTaiouNm;
    }

    /**
     * <p>[概 要] NG要因を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return NG要因
     */
    public String getNGyouin() {
        return this.nGyouin;
    }

    /**
     * <p>[概 要] NG要因を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNGyouin NG要因
     */
    public void setNGyouin(String newNGyouin) {
        this.nGyouin = newNGyouin;
    }

    /**
     * <p>[概 要] 連絡先会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先会社名称
     */
    public String getRenrakusakiKNm() {
        return this.renrakusakiKNm;
    }

    /**
     * <p>[概 要] 連絡先会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakusakiKNm 連絡先会社名称
     */
    public void setRenrakusakiKNm(String newRenrakusakiKNm) {
        this.renrakusakiKNm = newRenrakusakiKNm;
    }

    /**
     * <p>[概 要] 連絡先部署を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先部署
     */
    public String getRenrakusakiBS() {
        return this.renrakusakiBS;
    }

    /**
     * <p>[概 要] 連絡先部署を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakusakiBS 連絡先部署
     */
    public void setRenrakusakiBS(String newRenrakusakiBS) {
        this.renrakusakiBS = newRenrakusakiBS;
    }

    /**
     * <p>[概 要] 対応元部署を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元部署
     */
    public String getTaiouBS() {
        return this.taiouBS;
    }

    /**
     * <p>[概 要] 対応元部署を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouBS 対応元部署
     */
    public void setTaiouBS(String newTaiouBS) {
        this.taiouBS = newTaiouBS;
    }

    /**
     * <p>[概 要] 対応元会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元会社名称
     */
    public String getTaiouKNm() {
        return this.taiouKNm;
    }

    /**
     * <p>[概 要] 対応元会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouKNm 対応元会社名称
     */
    public void setTaiouKNm(String newTaiouKNm) {
        this.taiouKNm = newTaiouKNm;
    }

    /**
     * <p>[概 要] 連絡先を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先
     */
    public String getRenrakusaki() {
        return this.renrakusaki;
    }

    /**
     * <p>[概 要] 連絡先を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakusaki 連絡先
     */
    public void setRenrakusaki(String newRenrakusaki) {
        this.renrakusaki = newRenrakusaki;
    }

    /**
     * <p>[概 要] 送信手段CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 送信手段CD
     */
    public String getSousinCD() {
        return this.sousinCD;
    }

    /**
     * <p>[概 要] 送信手段CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSousinCD 送信手段CD
     */
    public void setSousinCD(int newSousinCD) {
        this.sousinCD = String.valueOf(newSousinCD);
    }

    /**
     * <p>[概 要] 連絡・情報配信識別ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・情報配信識別ＣＤ
     */
    public String getRenrakujyouhouHaisinCD() {
        return this.renrakujyouhouHaisinCD;
    }

    /**
     * <p>[概 要] 連絡・情報配信識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakujyouhouHaisinCD 連絡・情報配信識別ＣＤ
     */
    public void setRenrakujyouhouHaisinCD(int newRenrakujyouhouHaisinCD) {
        this.renrakujyouhouHaisinCD = String.valueOf(newRenrakujyouhouHaisinCD);
    }

    /**
     * <p>[概 要] 連絡内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容
     */
    public String getRenrakuNaiyou() {
        return this.renrakuNaiyou;
    }

    /**
     * <p>[概 要] 連絡内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNaiyou 連絡内容
     */
    public void setRenrakuNaiyou(String newRenrakuNaiyou) {
        this.renrakuNaiyou = newRenrakuNaiyou;
    }

    /**
     * <p>[概 要] 連絡先区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先区分
     */
    public String getRenrakusakiKubun() {
        return this.renrakusakiKubun;
    }

    /**
     * <p>[概 要] 連絡先区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakusakiKubun 連絡先区分
     */
    public void setRenrakusakiKubun(int newRenrakusakiKubun) {
        this.renrakusakiKubun = String.valueOf(newRenrakusakiKubun);
    }

    /**
     * <p>[概 要] メーカ名CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ名CD
     */
    public String getMakerNmCD() {
        return this.makerNmCD;
    }

    /**
     * <p>[概 要] メーカ名CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerNmCD メーカ名CD
     */
    public void setMakerNmCD(int newMakerNmCD) {
        this.makerNmCD = String.valueOf(newMakerNmCD);
    }

    /**
     * <p>[概 要] メーカ連絡先CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ連絡先CD
     */
    public String getMakerRenCD() {
        return this.makerRenCD;
    }

    /**
     * <p>[概 要] メーカ連絡先CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerRenCD メーカ連絡先CD
     */
    public void setMakerRenCD(int newMakerRenCD) {
        this.makerRenCD = String.valueOf(newMakerRenCD);
    }

    /**
     * <p>[概 要] 自動／手動区分ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動／手動区分ＣＤ
     */
    public String getJidouSyudouCD() {
        return this.jidouSyudouCD;
    }

    /**
     * <p>[概 要] 自動／手動区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJidouSyudouCD 自動／手動区分ＣＤ
     */
    public void setJidouSyudouCD(int newJidouSyudouCD) {
        this.jidouSyudouCD = String.valueOf(newJidouSyudouCD);
    }

    /**
     * <p>[概 要] 実行者会社名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行者会社名称
     */
    public String getJikkousyaKaisyaNm() {
        return this.jikkousyaKaisyaNm;
    }

    /**
     * <p>[概 要] 実行者会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJikkousyaKaisyaNm 実行者会社名称
     */
    public void setJikkousyaKaisyaNm(String newJikkousyaKaisyaNm) {
        this.jikkousyaKaisyaNm = newJikkousyaKaisyaNm;
    }

    /**
     * <p>[概 要] 実行者部署名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行者部署名称
     */
    public String getJikkousyaBsyoNm() {
        return this.jikkousyaBsyoNm;
    }

    /**
     * <p>[概 要] 実行者部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJikkousyaBsyoNm 実行者部署名称
     */
    public void setJikkousyaBsyoNm(String newJikkousyaBsyoNm) {
        this.jikkousyaBsyoNm = newJikkousyaBsyoNm;
    }

    /**
     * <p>[概 要] 実行者名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行者名称
     */
    public String getJikkousyaNm() {
        return this.jikkousyaNm;
    }

    /**
     * <p>[概 要] 実行者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJikkousyaNm 実行者名称
     */
    public void setJikkousyaNm(String newJikkousyaNm) {
        this.jikkousyaNm = newJikkousyaNm;
    }

    /**
     * <p>[概 要] メール受領確認日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メール受領確認日時
     */
    public Timestamp getAudiJryoDt() {
        return this.audiJryoDt;
    }

    /**
     * <p>[概 要] メール受領確認日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAudiJryoDt メール受領確認日時
     */
    public void setAudiJryoDt(Timestamp newAudiJryoDt) {
        this.audiJryoDt = newAudiJryoDt;
    }

    /**
     * <p>[概 要] ユーザ区分名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分名称
     */
    public String getUserKbnNm() {
        return this.userKbnNm;
    }

    /**
     * <p>[概 要] ユーザ区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnNm ユーザ区分名称
     */
    public void setUserKbnNm(String newUserKbnNm) {
        this.userKbnNm = newUserKbnNm;
    }

    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public String getKeihouID() {
        return this.keihouID;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouID 警報ID
     */
    public void setKeihouID(Long newKeihouID) {
        this.keihouID = String.valueOf(newKeihouID);
    }

    /**
     * <p>[概 要] 連絡情報配信履歴IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡情報配信履歴ID
     */
    public String getRenrakuJyouhouHaisinRID() {
        return this.renrakuJyouhouHaisinRID;
    }

    /**
     * <p>[概 要] 連絡情報配信履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuJyouhouHaisinRID 連絡情報配信履歴ID
     */
    public void setRenrakuJyouhouHaisinRID(String newRenrakuJyouhouHaisinRID) {
        this.renrakuJyouhouHaisinRID = newRenrakuJyouhouHaisinRID;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", taioukihonID = ");
        sb.append(taioukihonID);
        sb.append(", renrakusakiID = ");
        sb.append(renrakusakiID);
        sb.append(", renrakusakiKubun = ");
        sb.append(renrakusakiKubun);
        sb.append(", makerNmCD = ");
        sb.append(makerNmCD);
        sb.append(", makerRenCD = ");
        sb.append(makerRenCD);
        sb.append(", renrakuJyouhouHaisinRID = ");
        sb.append(renrakuJyouhouHaisinRID);
        sb.append(", renrakujyouhouHaisinCD = ");
        sb.append(renrakujyouhouHaisinCD);
        sb.append(", jidouSyudouCD = ");
        sb.append(jidouSyudouCD);
        sb.append(", jikkousyaKaisyaNm = ");
        sb.append(jikkousyaKaisyaNm);
        sb.append(", jikkousyaBsyoNm = ");
        sb.append(jikkousyaBsyoNm);
        sb.append(", jikkousyaNm = ");
        sb.append(jikkousyaNm);
        sb.append(", userKbnNm = ");
        sb.append(userKbnNm);
        sb.append(", taiouKNm = ");
        sb.append(taiouKNm);
        sb.append(", taioumotoNm = ");
        sb.append(taioumotoNm);
        sb.append(", taiouBS = ");
        sb.append(taiouBS);
        sb.append(", renrakusakiKNm = ");
        sb.append(renrakusakiKNm);
        sb.append(", renrakusakiBS = ");
        sb.append(renrakusakiBS);
        sb.append(", renrakuAiteNm = ");
        sb.append(renrakuAiteNm);
        sb.append(", sousinCD = ");
        sb.append(sousinCD);
        sb.append(", renrakusaki = ");
        sb.append(renrakusaki);
        sb.append(", renrakuNitiji = ");
        sb.append(renrakuNitiji);
        sb.append(", renrakuKekka = ");
        sb.append(renrakuKekka);
        sb.append(", renrakuNaiyou = ");
        sb.append(renrakuNaiyou);
        sb.append(", nGyouin = ");
        sb.append(nGyouin);
        sb.append(", audiJryoDt = ");
        sb.append(audiJryoDt);
        sb.append(", keihouID = ");
        sb.append(keihouID);

        return sb.toString();

    }
}

/*
 * $Log: SComPublishHistoryAndDispEntryBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
