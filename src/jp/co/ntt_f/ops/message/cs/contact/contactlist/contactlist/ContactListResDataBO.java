package jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 連絡先一覧表示情報検索用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/4/07 CWK2-0030 SI4 対応。</p>
 * <p>[環 境] Java2SDK 1.3.1, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣
 */
public class ContactListResDataBO extends AbstractCsMessage{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContactListResDataBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 連絡先ID(-?対応)です。
     */
    private String renrakuId = null;

    /**
     * 連絡先KEYです。
     */
    private String renrakuKey = null;

    /**
     * 連絡先区分です。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;

    /**
     * 連絡先(会社CD)です。
     */
    private int kaisyaCd = NullValueConstants.INT_NULL;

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
     * 電話番号(会社昼間)です。
     */
    private String tel1 = null;

    /**
     * 電話番号(会社夜間)です。
     */
    private String tel2 = null;

    /**
     * 電話番号(携帯)です。
     */
    private String tel3 = null;

    /**
     * 電話番号(自宅)です。
     */
    private String tantoTel = null;

    /**
     * FAX番号です。
     */
    private String fax = null;

    /**
     * ポケベル番号です。
     */
    private String pokebellTel = null;

    /**
     * メールアドレス(会社)です。
     */
    private String mail1 = null;

    /**
     * メールアドレス(携帯)です。
     */
    private String mail2 = null;

    /**
     * メールアドレス(自宅)です。
     */
    private String mail3 = null;

    /**
     * 所在地です。
     */
    private String address = null;

    /**
     * 記事です。
     */
    private String kiji = null;

    /**
     * 取扱物品です。
     */
    private String goods = null;

    /**
     * 調達時間です。
     */
    private String tyoutatuTm = null;

    /**
     * 特記事項です。
     */
    private String tokkiKiji = null;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CD(-?対応)です。
     */
    private int sitenCdEx = NullValueConstants.INT_NULL;

    /**
     * ブロック支店名称です。
     */
    private String sitenNm = null;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CD(-?対応)です。
     */
    private int eigyoCdEx = NullValueConstants.INT_NULL;

    /**
     * 県域支店名称です。
     */
    private String eigyoNm = null;

    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;

    /**
     * サービスセンタCD(-?対応)です。
     */
    private int scCdEx = NullValueConstants.INT_NULL;

    /**
     * サービスセンタ名称です。
     */
    private String scNm = null;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * ビルID(-?対応)です。
     */
    private String billIdEx = null;

    /**
     * ビル名称です。
     */
    private String billNm = null;

    /**
     * 打ち合わせ電話番号(内線番号)です。
     */
    private String extTel = null;

    /**
     * 電力室電話番号(自ビル収容)です。
     */
    private String renrakuTel1 = null;

    /**
     * 電力室電話番号番号(他ビル収容)です。
     */
    private String renrakuTel2 = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ContactListResDataBO() {
        super();
    }
    
    /**
     * <p>[概 要] 所在地を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 所在地
     */
    public String getAddress() {
        return address;
    }

    /**
     * <p>[概 要] 所在地を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAddress 所在地
     */
    public void setAddress(String newAddress) {
        address = newAddress;
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] ビルID(-?対応)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID(-?対応)
     */
    public String getBillIdEx() {
        return billIdEx;
    }

    /**
     * <p>[概 要] ビルID(-?対応)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillIdEx ビルID(-?対応)
     */
    public void setBillIdEx(String newBillIdEx) {
        billIdEx = newBillIdEx;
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
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CD(-?対応)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD(-?対応)
     */
    public int getEigyoCdEx() {
        return eigyoCdEx;
    }

    /**
     * <p>[概 要] 県域支店CD(-?対応)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCdEx 県域支店CD(-?対応)
     */
    public void setEigyoCdEx(int newEigyoCdEx) {
        eigyoCdEx = newEigyoCdEx;
    }

    /**
     * <p>[概 要] 県域支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店名称
     */
    public String getEigyoNm() {
        return eigyoNm;
    }

    /**
     * <p>[概 要] 県域支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoNm 県域支店名称
     */
    public void setEigyoNm(String newEigyoNm) {
        eigyoNm = newEigyoNm;
    }

    /**
     * <p>[概 要] 打ち合わせ電話番号(内線番号)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 打ち合わせ電話番号(内線番号)
     */
    public String getExtTel() {
        return extTel;
    }

    /**
     * <p>[概 要] 打ち合わせ電話番号(内線番号)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExtTel 打ち合わせ電話番号(内線番号)
     */
    public void setExtTel(String newExtTel) {
        extTel = newExtTel;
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
     * <p>[概 要] 取扱物品を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取扱物品
     */
    public String getGoods() {
        return goods;
    }

    /**
     * <p>[概 要] 取扱物品を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGoods 取扱物品
     */
    public void setGoods(String newGoods) {
        goods = newGoods;
    }

    /**
     * <p>[概 要] 連絡先(会社CD)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先(会社CD)
     */
    public int getKaisyaCd() {
        return kaisyaCd;
    }

    /**
     * <p>[概 要] 連絡先(会社CD)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKaisyaCd 連絡先(会社CD)
     */
    public void setKaisyaCd(int newKaisyaCd) {
        kaisyaCd = newKaisyaCd;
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
     * <p>[概 要] 記事を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事
     */
    public String getKiji() {
        return kiji;
    }

    /**
     * <p>[概 要] 記事を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKiji 記事
     */
    public void setKiji(String newKiji) {
        kiji = newKiji;
    }

    /**
     * <p>[概 要] メールアドレス(会社)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス(会社)
     */
    public String getMail1() {
        return mail1;
    }

    /**
     * <p>[概 要] メールアドレス(会社)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMail1 メールアドレス(会社)
     */
    public void setMail1(String newMail1) {
        mail1 = newMail1;
    }

    /**
     * <p>[概 要] メールアドレス(携帯)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス(携帯)
     */
    public String getMail2() {
        return mail2;
    }

    /**
     * <p>[概 要] メールアドレス(携帯)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMail2 メールアドレス(携帯)
     */
    public void setMail2(String newMail2) {
        mail2 = newMail2;
    }

    /**
     * <p>[概 要] メールアドレス(自宅)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールアドレス(自宅)
     */
    public String getMail3() {
        return mail3;
    }

    /**
     * <p>[概 要] メールアドレス(自宅)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMail3 メールアドレス(自宅)
     */
    public void setMail3(String newMail3) {
        mail3 = newMail3;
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
     * <p>[概 要] ポケベル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPokebellTel ポケベル番号
     */
    public void setPokebellTel(String newPokebellTel) {
        pokebellTel = newPokebellTel;
    }

    /**
     * <p>[概 要] 連絡先IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先ID
     */
    public String getRenrakuId() {
        return renrakuId;
    }

    /**
     * <p>[概 要] 連絡先IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuId 連絡先ID
     */
    public void setRenrakuId(String newRenrakuId) {
        renrakuId = newRenrakuId;
    }

    /**
     * <p>[概 要] 連絡先区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先区分
     */
    public int getRenrakuKbn() {
        return renrakuKbn;
    }

    /**
     * <p>[概 要] 連絡先区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKbn 連絡先区分
     */
    public void setRenrakuKbn(int newRenrakuKbn) {
        renrakuKbn = newRenrakuKbn;
    }

    /**
     * <p>[概 要] 連絡先KEYを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先KEY
     */
    public String getRenrakuKey() {
        return renrakuKey;
    }

    /**
     * <p>[概 要] 連絡先KEYを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKey 連絡先KEY
     */
    public void setRenrakuKey(String newRenrakuKey) {
        renrakuKey = newRenrakuKey;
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
     * <p>[概 要] 電力室電話番号(自ビル収容)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力室電話番号(自ビル収容)
     */
    public String getRenrakuTel1() {
        return renrakuTel1;
    }

    /**
     * <p>[概 要] 電力室電話番号(自ビル収容)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuTel1 電力室電話番号(自ビル収容)
     */
    public void setRenrakuTel1(String newRenrakuTel1) {
        renrakuTel1 = newRenrakuTel1;
    }

    /**
     * <p>[概 要] 電力室電話番号番号(他ビル収容)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力室電話番号番号(他ビル収容)
     */
    public String getRenrakuTel2() {
        return renrakuTel2;
    }

    /**
     * <p>[概 要] 電力室電話番号番号(他ビル収容)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuTel2 電力室電話番号番号(他ビル収容)
     */
    public void setRenrakuTel2(String newRenrakuTel2) {
        renrakuTel2 = newRenrakuTel2;
    }

    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタCD(-?対応)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD(-?対応)
     */
    public int getScCdEx() {
        return scCdEx;
    }

    /**
     * <p>[概 要] サービスセンタCD(-?対応)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCdEx サービスセンタCD(-?対応)
     */
    public void setScCdEx(int newScCdEx) {
        scCdEx = newScCdEx;
    }

    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ名称
     */
    public String getScNm() {
        return scNm;
    }

    /**
     * <p>[概 要] サービスセンタ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScNm サービスセンタ名称
     */
    public void setScNm(String newScNm) {
        scNm = newScNm;
    }

    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CD(-?対応)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD(-?対応)
     */
    public int getSitenCdEx() {
        return sitenCdEx;
    }

    /**
     * <p>[概 要] ブロック支店CD(-?対応)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCdEx ブロック支店CD(-?対応)
     */
    public void setSitenCdEx(int newSitenCdEx) {
        sitenCdEx = newSitenCdEx;
    }

    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店名称
     */
    public String getSitenNm() {
        return sitenNm;
    }

    /**
     * <p>[概 要] ブロック支店名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenNm ブロック支店名称
     */
    public void setSitenNm(String newSitenNm) {
        sitenNm = newSitenNm;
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
     * <p>[概 要] 電話番号(自宅)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号(自宅)
     */
    public String getTantoTel() {
        return tantoTel;
    }

    /**
     * <p>[概 要] 電話番号(自宅)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTantoTel 電話番号(自宅)
     */
    public void setTantoTel(String newTantoTel) {
        tantoTel = newTantoTel;
    }

    /**
     * <p>[概 要] 電話番号(会社昼間)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号(会社昼間)
     */
    public String getTel1() {
        return tel1;
    }

    /**
     * <p>[概 要] 電話番号(会社昼間)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTel1 電話番号(会社昼間)
     */
    public void setTel1(String newTel1) {
        tel1 = newTel1;
    }

    /**
     * <p>[概 要] 電話番号(会社夜間)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号(会社夜間)
     */
    public String getTel2() {
        return tel2;
    }

    /**
     * <p>[概 要] 電話番号(会社夜間)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTel2 電話番号(会社夜間)
     */
    public void setTel2(String newTel2) {
        tel2 = newTel2;
    }

    /**
     * <p>[概 要] 電話番号(携帯)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号(携帯)
     */
    public String getTel3() {
        return tel3;
    }

    /**
     * <p>[概 要] 電話番号(携帯)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTel3 電話番号(携帯)
     */
    public void setTel3(String newTel3) {
        tel3 = newTel3;
    }

    /**
     * <p>[概 要] 特記事項を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特記事項
     */
    public String getTokkiKiji() {
        return tokkiKiji;
    }

    /**
     * <p>[概 要] 特記事項を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTokkiKiji 特記事項
     */
    public void setTokkiKiji(String newTokkiKiji) {
        tokkiKiji = newTokkiKiji;
    }

    /**
     * <p>[概 要] 調達時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 調達時間
     */
    public String getTyoutatuTm() {
        return tyoutatuTm;
    }

    /**
     * <p>[概 要] 調達時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTyoutatuTm 調達時間
     */
    public void setTyoutatuTm(String newTyoutatuTm) {
        tyoutatuTm = newTyoutatuTm;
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
        sb.append(", renrakuKey = ");
        sb.append(renrakuKey);
        sb.append(", renrakuKbn = ");
        sb.append(renrakuKbn);
        sb.append(", kaisyaCd = ");
        sb.append(kaisyaCd);
        sb.append(", kaisyaNm = ");
        sb.append(kaisyaNm);
        sb.append(", renrakuNm = ");
        sb.append(renrakuNm);
        sb.append(", tantoNm = ");
        sb.append(tantoNm);
        sb.append(", tel1 = ");
        sb.append(tel1);
        sb.append(", tel2 = ");
        sb.append(tel2);
        sb.append(", tel3 = ");
        sb.append(tel3);
        sb.append(", tantoTel = ");
        sb.append(tantoTel);
        sb.append(", fax = ");
        sb.append(fax);
        sb.append(", pokebellTel = ");
        sb.append(pokebellTel);
        sb.append(", mail1 = ");
        sb.append(mail1);
        sb.append(", mail2 = ");
        sb.append(mail2);
        sb.append(", mail3 = ");
        sb.append(mail3);
        sb.append(", address = ");
        sb.append(address);
        sb.append(", kiji = ");
        sb.append(kiji);
        sb.append(", goods = ");
        sb.append(goods);
        sb.append(", tyoutatuTm = ");
        sb.append(tyoutatuTm);
        sb.append(", tokkiKiji = ");
        sb.append(tokkiKiji);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenCdEx = ");
        sb.append(sitenCdEx);
        sb.append(", sitenNm = ");
        sb.append(sitenNm);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoCdEx = ");
        sb.append(eigyoCdEx);
        sb.append(", eigyoNm = ");
        sb.append(eigyoNm);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scCdEx = ");
        sb.append(scCdEx);
        sb.append(", scNm = ");
        sb.append(scNm);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billIdEx = ");
        sb.append(billIdEx);
        sb.append(", billNm = ");
        sb.append(billNm);
        sb.append(", extTel = ");
        sb.append(extTel);
        sb.append(", renrakuTel1 = ");
        sb.append(renrakuTel1);
        sb.append(", renrakuTel2 = ");
        sb.append(renrakuTel2);

        return sb.toString();
    }
}

/*
 * $Log: ContactListResDataBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
