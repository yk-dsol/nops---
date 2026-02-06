package jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 対応先一覧情報検索用レスポンスの対応先情報BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.3.1, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/01 CWK2-0297 SI4 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/01 森 美也子 CWK2-0297 SI4
 */
public class CoressShareSrchResDataBO extends AbstractCsMessage{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CoressShareSrchResDataBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 連絡先(会社名)です。
     */
    private String kaisyaNm = null;

    /**
     * 連絡先(部署)です。
     */
    private String renrakuNm = null;

    /**
     * 連絡先(担当者)です。
     */
    private String tantoNm = null;

    /**
     * 電話番号です。
     */
    private String tel = null;

    /**
     * 連絡先電話番号です。
     */
    private String renrakuTel = null;

    /**
     * FAX番号です。
     */
    private String fax = null;

    /**
     * メールアドレスです。
     */
    private String mail = null;

    /**
     * ポケベル番号です。
     */
    private String pokebellTel = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * 顧客IDです。
     */
    private String kokyakuId = null;

    /**
     * 会社（お客様）です。
     */
    private String customerNm = null;

    /**
     * 部署名です。
     */
    private String busyoNm = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CoressShareSrchResDataBO() {
        super();
    }

    /**
     * <p>[概 要] 連絡先(会社名)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先(会社名)
     */
    public String getKaisyaNm() {
        return kaisyaNm;
    }

    /**
     * <p>[概 要] 連絡先(会社名)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaisyaNm 連絡先(会社名)
     */
    public void setKaisyaNm(String newKaisyaNm) {
        kaisyaNm = newKaisyaNm;
    }

    /**
     * <p>[概 要] 連絡先(部署)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先(部署)
     */
    public String getRenrakuNm() {
        return renrakuNm;
    }

    /**
     * <p>[概 要] 連絡先(部署)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNm 連絡先(部署)
     */
    public void setRenrakuNm(String newRenrakuNm) {
        renrakuNm = newRenrakuNm;
    }

    /**
     * <p>[概 要] 連絡先(担当者)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先(担当者)
     */
    public String getTantoNm() {
        return tantoNm;
    }

    /**
     * <p>[概 要] 連絡先(担当者)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTantoNm 連絡先(担当者)
     */
    public void setTantoNm(String newTantoNm) {
        tantoNm = newTantoNm;
    }

    /**
     * <p>[概 要] 電話番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号
     */
    public String getTel() {
        return tel;
    }

    /**
     * <p>[概 要] 電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTel 電話番号
     */
    public void setTel(String newTel) {
        tel = newTel;
    }

    /**
     * <p>[概 要] 連絡先電話番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先電話番号
     */
    public String getRenrakuTel() {
        return renrakuTel;
    }

    /**
     * <p>[概 要] 連絡先電話番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuTel 連絡先電話番号
     */
    public void setRenrakuTel(String newRenrakuTel) {
        renrakuTel = newRenrakuTel;
    }

    /**
     * <p>[概 要] ポケベル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ポケベル番号
     */
    public String getPokebellTel() {
        return pokebellTel;
    }

    /**
     * <p>[概 要] メールアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス
     */
    public String getMail() {
        return mail;
    }

    /**
     * <p>[概 要] メールアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMail メールアドレス
     */
    public void setMail(String newMail) {
        mail = newMail;
    }

    /**
     * <p>[概 要] FAX番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FAX番号
     */
    public String getFax() {
        return fax;
    }

    /**
     * <p>[概 要] FAX番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFax FAX番号
     */
    public void setFax(String newFax) {
        fax = newFax;
    }

    /**
     * <p>[概 要] ポケベル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPokebellTel ポケベル番号
     */
    public void setPokebellTel(String newPokebellTel) {
        pokebellTel = newPokebellTel;
    }

    /**
     * <p>[概 要] ビル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル名称
     */
    public String getBillNm() {
        return billNm;
    }

    /**
     * <p>[概 要] ビル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillNm ビル名称
     */
    public void setBillNm(String newBillNm) {
        billNm = newBillNm;
    }

    /**
     * <p>[概 要] 顧客IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 顧客ID
     */
    public String getKokyakuId() {
        return kokyakuId;
    }

    /**
     * <p>[概 要] 顧客IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKokyakuId 顧客ID
     */
    public void setKokyakuId(String newKokyakuId) {
        kokyakuId = newKokyakuId;
    }

    /**
     * <p>[概 要] 会社（お客様）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社（お客様）
     */
    public String getCustomerNm() {
        return customerNm;
    }

    /**
     * <p>[概 要] 会社（お客様）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCustomerNm 会社（お客様）
     */
    public void setCustomerNm(String newCustomerNm) {
        customerNm = newCustomerNm;
    }

    /**
     * <p>[概 要] 部署名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名
     */
    public String getBusyoNm() {
        return busyoNm;
    }

    /**
     * <p>[概 要] 部署名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusyoNm 部署名
     */
    public void setBusyoNm(String newBusyoNm) {
        busyoNm = newBusyoNm;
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
        sb.append(", kaisyaNm = ");
        sb.append(kaisyaNm);
        sb.append(", renrakuNm = ");
        sb.append(renrakuNm);
        sb.append(", tantoNm = ");
        sb.append(tantoNm);
        sb.append(", tel = ");
        sb.append(tel);
        sb.append(", renrakuTel = ");
        sb.append(renrakuTel);
        sb.append(", fax = ");
        sb.append(fax);
        sb.append(", mail = ");
        sb.append(mail);
        sb.append(", pokebellTel = ");
        sb.append(pokebellTel);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", kokyakuId = ");
        sb.append(kokyakuId);
        sb.append(", customerNm = ");
        sb.append(customerNm);
        sb.append(", busyoNm = ");
        sb.append(busyoNm);

        return sb.toString();
    }
}

/*
 * $Log: CoressShareSrchResDataBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
