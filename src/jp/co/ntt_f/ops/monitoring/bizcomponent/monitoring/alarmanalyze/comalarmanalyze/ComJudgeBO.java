package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.comalarmanalyze;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 共有判定永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class ComJudgeBO implements IBusinessObject {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComJudgeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 親ビルIDです。
     */
    private String billOyaId;

    /**
     * 目的区分です。
     */
    private int moktkiKbn = NullValueConstants.INT_NULL;

    /**
     * 子ビルIDです。
     */
    private String billKoId;

    /**
     * ブロック支店CD（子ビル）です。
     */
    private int sitenKoCd;

    /**
     * 県域支店CD（子ビル）です。
     */
    private int eigyoKoCd;

    /**
     * サービスセンタCD（子ビル）です。
     */
    private int scKoCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComJudgeBO() {

        super();
    }


    /**
     * <p>[概 要] 親ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親ビルID
     */
    public String getBillOyaId() {

        return billOyaId;
    }

    /**
     * <p>[概 要] 親ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillOyaId 親ビルID
     */
    public void setBillOyaId(String newBillOyaId) {

        billOyaId = newBillOyaId;
    }

    /**
     * <p>[概 要] 目的区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 目的区分
     */
    public int getMoktkiKbn() {

        return moktkiKbn;
    }

    /**
     * <p>[概 要] 目的区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMoktkiKbn 目的区分
     */
    public void setMoktkiKbn(int newMoktkiKbn) {

        moktkiKbn = newMoktkiKbn;
    }

    /**
     * <p>[概 要] 子ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子ビルID
     */
    public String getBillKoId() {

        return billKoId;
    }

    /**
     * <p>[概 要] 子ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillKoId 子ビルID
     */
    public void setBillKoId(String newBillKoId) {

        billKoId = newBillKoId;
    }

    /**
     * <p>[概 要] 県域支店CD（子ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD（子ビル）
     */
    public int getEigyoKoCd() {
        return eigyoKoCd;
    }

    /**
     * <p>[概 要] 県域支店CD（子ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoKoCd 県域支店CD（子ビル）
     */
    public void setEigyoKoCd(int newEigyoKoCd) {
        this.eigyoKoCd = newEigyoKoCd;
    }

    /**
     * <p>[概 要] サービスセンタCD（子ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD（子ビル）
     */
    public int getScKoCd() {
        return scKoCd;
    }

    /**
     * <p>[概 要] サービスセンタCD（子ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScKoCd サービスセンタCD（子ビル）
     */
    public void setScKoCd(int newScKoCd) {
        this.scKoCd = newScKoCd;
    }

    /**
     * <p>[概 要] ブロック支店CD（子ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD（子ビル）
     */
    public int getSitenKoCd() {
        return sitenKoCd;
    }

    /**
     * <p>[概 要] ブロック支店CD（子ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenKoCd ブロック支店CD（子ビル）
     */
    public void setSitenKoCd(int newSitenKoCd) {
        this.sitenKoCd = newSitenKoCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billOyaId = ");
        sb.append(billOyaId);
        sb.append(", moktkiKbn = ");
        sb.append(moktkiKbn);
        sb.append(", billKoId = ");
        sb.append(billKoId);
        sb.append(", sitenKoCd = ");
        sb.append(sitenKoCd);
        sb.append(", eigyoKoCd = ");
        sb.append(eigyoKoCd);
        sb.append(", scKoCd = ");
        sb.append(scKoCd);

        return sb.toString();

    }
}

/*
 * $Log: ComJudgeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
