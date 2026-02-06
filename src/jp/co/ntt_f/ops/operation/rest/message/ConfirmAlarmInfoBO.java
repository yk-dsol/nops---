package jp.co.ntt_f.ops.operation.rest.message;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>[概 要] WJシステムの警報確認（消込）要求電文内の警報情報の格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 陳 ろ
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"genId", "keihoId", "genRestFlg", "keihoSbtCd", "keihoSbtNm",
        "keihouNm", "taioubunruiNm", "sotiId", "floorCd", "floorNm", "sitenCd", "eigyoCd",
        "scCd", "sisnjgshCd", "sisnkaiBiCd", "sisnkaiSotaCd", "sisnkaiTaNm"})
public class ConfirmAlarmInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 発生警報ID
     */
    private String genId;

    /**
     * (発生または復旧)警報IDです。
     */
    private String keihoId;

    /**
     * 発生･復旧フラグです。
     */
    private String genRestFlg;

    /**
     * 警報種別CDです。
     */
    private String keihoSbtCd;

    /**
     * 警報種別名称です。
     */
    private String keihoSbtNm;

    /**
     * 警報内容名称です。
     */
    private String keihouNm;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 設置フロアＣＤです。
     */
    private String floorCd;

    /**
     * 設置フロア名称です。
     */
    private String floorNm;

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
     * 資産管理事業所ＣＤです。
     */
    private String sisnjgshCd;

    /**
     * 資産管理会社ＣＤ（ビル）です。
     */
    private String sisnkaiBiCd;

    /**
     * 資産管理会社ＣＤ（装置・混在）です。
     */
    private String sisnkaiSotaCd;

    /**
     * 資産管理会社名称（混在）です。
     */
    private String sisnkaiTaNm;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmInfoBO() {

    }

    /**
     * <p>[概 要] 発生警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 発生警報ID
     */
    public String getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newGenId 発生警報ID
     */
    public void setGenId(String newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] (発生または復旧)警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return (発生または復旧)警報ID
     */
    public String getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] (発生または復旧)警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newKeihoId (発生または復旧)警報ID
     */
    public void setKeihoId(String newKeihoId) {
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return : GenRestFlg 発生・復旧フラグ
     */
    public String getGenRestFlg() {
        return genRestFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 発生："1"、復旧："0"。</p>
     * 
     * @param newGenRestFlg 発生・復旧フラグ
     */
    public void setGenRestFlg(String newGenRestFlg) {
        genRestFlg = newGenRestFlg;
    }

    /**
     * <p>[概 要] 警報種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 警報種別CD
     */
    public String getKeihoSbtCd() {
        return keihoSbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newKeihoSbtCd 警報種別CD
     */
    public void setKeihoSbtCd(String newKeihoSbtCd) {
        keihoSbtCd = newKeihoSbtCd;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 警報種別名称
     */
    public String getKeihoSbtNm() {
        return keihoSbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newKeihoSbtNm 警報種別名称
     */
    public void setKeihoSbtNm(String newKeihoSbtNm) {
        keihoSbtNm = newKeihoSbtNm;
    }

    /**
     * <p>[概 要] 警報内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {
        keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 設置フロアＣＤ
     */
    public String getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(String newFloorCd) {
        floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 設置フロア名称
     */
    public String getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(String newFloorNm) {
        floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return ブロック支店ＣＤ
     */
    public String getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(String newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 県域支店ＣＤ
     */
    public String getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(String newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return サービスセンタＣＤ
     */
    public String getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(String newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 資産管理事業所ＣＤ
     */
    public String getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(String newSisnjgshCd) {
        sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 資産管理会社ＣＤ（ビル）
     */
    public String getSisnkaiBiCd() {
        return sisnkaiBiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newSisnkaiBiCd 資産管理会社ＣＤ（ビル）
     */
    public void setSisnkaiBiCd(String newSisnkaiBiCd) {
        sisnkaiBiCd = newSisnkaiBiCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 資産管理会社ＣＤ（装置・混在）
     */
    public String getSisnkaiSotaCd() {
        return sisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置・混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newSisnkaiSotaCd 資産管理会社ＣＤ（装置・混在）
     */
    public void setSisnkaiSotaCd(String newSisnkaiSotaCd) {
        sisnkaiSotaCd = newSisnkaiSotaCd;
    }

    /**
     * <p>[概 要] 資産管理会社名称（混在）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 資産管理会社名称（混在）
     */
    public String getSisnkaiTaNm() {
        return sisnkaiTaNm;
    }

    /**
     * <p>[概 要] 資産管理会社名称（混在）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @param newSisnkaiTaNm 資産管理会社名称（混在）
     */
    public void setSisnkaiTaNm(String newSisnkaiTaNm) {
        sisnkaiTaNm = newSisnkaiTaNm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * 
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("genId = ");
        sb.append(genId);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", genRestFlg = ");
        sb.append(genRestFlg);
        sb.append(", keihoSbtCd = ");
        sb.append(keihoSbtCd);
        sb.append(", keihoSbtNm = ");
        sb.append(keihoSbtNm);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnkaiBiCd = ");
        sb.append(sisnkaiBiCd);
        sb.append(", sisnkaiSotaCd = ");
        sb.append(sisnkaiSotaCd);
        sb.append(", sisnkaiTaNm = ");
        sb.append(sisnkaiTaNm);

        return sb.toString();
    }
}

/*
 * $Log$
 */
