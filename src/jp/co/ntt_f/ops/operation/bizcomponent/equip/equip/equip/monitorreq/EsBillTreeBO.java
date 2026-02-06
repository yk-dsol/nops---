package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.util.Date;

import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ビル階層のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public class EsBillTreeBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsBillTreeBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ビル階層ＩＤです。
     */
    private String billtreeId;

    /**
     *  親ビルＩＤです。
     */
    private String billOyaId;

    /**
     *  ブロック支店ＣＤ（子ビル）です。
     */
    private int sitenKoCd;

    /**
     *  県域支店ＣＤ（子ビル）です。
     */
    private int eigyoKoCd;

    /**
     *  サービスセンタＣＤ（子ビル）です。
     */
    private int scKoCd;

    /**
     *  子ビルＩＤです。
     */
    private String billKoId;

    /**
     *  目的区分です。
     */
    private int moktkiKbn;

    /**
     *  データ作成日時です。
     */
    private Date dataTimestanp;

    /**
     *  レコード更新日時です。
     */
    private Date recTimestamp;

    /**
     *  レコード更新者です。
     */
    private String recUpdateId;

    /**
     * データ作成対象ＩＤです。
     */
    private String dataSatblId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成BO
     */
    public EsBillTreeBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] ビル階層ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilltreeId ビル階層ＩＤ
     */
    public void setBilltreeId(String newBilltreeId) {
        this.billtreeId = newBilltreeId;
    }

    /**
     * <p>[概 要] ビル階層ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル階層ＩＤ
     */
    public String getBilltreeId() {
        return this.billtreeId;
    }

    /**
     * <p>[概 要] 親ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillOyaId 親ビルＩＤ
     */
    public void setBillOyaId(String newBillOyaId) {
        this.billOyaId = newBillOyaId;
    }

    /**
     * <p>[概 要] 親ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親ビルＩＤ
     */
    public String getBillOyaId() {
        return this.billOyaId;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤ（子ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenKoCd ブロック支店ＣＤ（子ビル）
     */
    public void setSitenKoCd(int newSitenKoCd) {
        this.sitenKoCd = newSitenKoCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤ（子ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店ＣＤ（子ビル）
     */
    public int getSitenKoCd() {
        return this.sitenKoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤ（子ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoKoCd 県域支店ＣＤ（子ビル）
     */
    public void setEigyoKoCd(int newEigyoKoCd) {
        this.eigyoKoCd = newEigyoKoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤ（子ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店ＣＤ（子ビル）
     */
    public int getEigyoKoCd() {
        return this.eigyoKoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤ（子ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScKoCd サービスセンタＣＤ（子ビル）
     */
    public void setScKoCd(int newScKoCd) {
        this.scKoCd = newScKoCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤ（子ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタＣＤ（子ビル）
     */
    public int getScKoCd() {
        return this.scKoCd;
    }

    /**
     * <p>[概 要] 子ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKoId 子ビルＩＤ
     */
    public void setBillKoId(String newBillKoId) {
        this.billKoId = newBillKoId;
    }

    /**
     * <p>[概 要] 子ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子ビルＩＤ
     */
    public String getBillKoId() {
        return this.billKoId;
    }

    /**
     * <p>[概 要] 目的区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMoktkiKbn 目的区分
     */
    public void setMoktkiKbn(int newMoktkiKbn) {
        this.moktkiKbn = newMoktkiKbn;
    }

    /**
     * <p>[概 要] 目的区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 目的区分
     */
    public int getMoktkiKbn() {
        return this.moktkiKbn;
    }

    /**
     * <p>[概 要] データ作成日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataTimestanp データ作成日時
     */
    public void setDataTimestanp(Date newDataTimestanp) {
        this.dataTimestanp = newDataTimestanp;
    }

    /**
     * <p>[概 要] データ作成日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成日時
     */
    public Date getDataTimestanp() {
        return this.dataTimestanp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Date newRecTimestamp) {
        this.recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Date getRecTimestamp() {
        return this.recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        this.recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return this.recUpdateId;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象ＩＤ
     */
    public void setDataSatblId(String newDataSatblId) {
        this.dataSatblId = newDataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ＩＤ
     */
    public String getDataSatblId() {
        return this.dataSatblId;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append("billtreeId = ");
        sb.append(billtreeId);
        sb.append(", billOyaId = ");
        sb.append(billOyaId);
        sb.append(", sitenKoCd = ");
        sb.append(sitenKoCd);
        sb.append(", eigyoKoCd = ");
        sb.append(eigyoKoCd);
        sb.append(", scKoCd = ");
        sb.append(scKoCd);
        sb.append(", billKoId = ");
        sb.append(billKoId);
        sb.append(", moktkiKbn = ");
        sb.append(moktkiKbn);
        sb.append(", dataTimestanp = ");
        sb.append(dataTimestanp);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        sb.append(", dataSatblId = ");
        sb.append(dataSatblId);
        return sb.toString();
    }
}

/*
 * $Log: EsBillTreeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */