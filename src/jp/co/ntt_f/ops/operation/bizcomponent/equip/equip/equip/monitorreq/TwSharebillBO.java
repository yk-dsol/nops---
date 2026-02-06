package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;

/**
 * <p>[概 要] 停電／エンジン共有ビルのビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwSharebillBO extends AbstractDataSakuseiBO implements IBusinessObject {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSharebillBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     *  レコードIDです。
     */
    private String recId;

    /**
     *  タイムスタンプです。
     */
    private String timestamp;

    /**
     *  県域支店コードです。
     */
    private String eigyoCd;

    /**
     *  親ビルIDです。
     */
    private String oyaBillId;

    /**
     *  子ビルIDです。
     */
    private String koBillId;

    /**
     *  目的区分です。
     */
    private String mokutekiKbn;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成要求管理テーブル格納クラス
     */
    public TwSharebillBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] レコードIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecId レコードID
     */
    public void setRecId(String newRecId) {
        this.recId = newRecId;
    }

    /**
     * <p>[概 要] レコードIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコードID
     */
    public String getRecId() {
        return this.recId;
    }

    /**
     * <p>[概 要] タイムスタンプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTimestamp タイムスタンプ
     */
    public void setTimestamp(String newTimestamp) {
        this.timestamp = newTimestamp;
    }

    /**
     * <p>[概 要] タイムスタンプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイムスタンプ
     */
    public String getTimestamp() {
        return this.timestamp;
    }

    /**
     * <p>[概 要] 県域支店コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店コード
     */
    public void setEigyoCd(String newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店コード
     */
    public String getEigyoCd() {
        return this.eigyoCd;
    }

    /**
     * <p>[概 要] 親ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOyaBillId 親ビルID
     */
    public void setOyaBillId(String newOyaBillId) {
        this.oyaBillId = newOyaBillId;
    }

    /**
     * <p>[概 要] 親ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親ビルID
     */
    public String getOyaBillId() {
        return this.oyaBillId;
    }

    /**
     * <p>[概 要] 子ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKoBillId 子ビルID
     */
    public void setKoBillId(String newKoBillId) {
        this.koBillId = newKoBillId;
    }

    /**
     * <p>[概 要] 子ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子ビルID
     */
    public String getKoBillId() {
        return this.koBillId;
    }

    /**
     * <p>[概 要] 目的区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMokutekiKbn 目的区分
     */
    public void setMokutekiKbn(String newMokutekiKbn) {
        this.mokutekiKbn = newMokutekiKbn;
    }

    /**
     * <p>[概 要] 目的区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 目的区分
     */
    public String getMokutekiKbn() {
        return this.mokutekiKbn;
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("recId= ");
        sb.append(recId);

        sb.append(", timestamp = ");
        sb.append(timestamp);

        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);

        sb.append(", oyaBillId = ");
        sb.append(oyaBillId);

        sb.append(", koBillId = ");
        sb.append(koBillId);

        sb.append(", mokutekiKbn = ");
        sb.append(mokutekiKbn);

        return sb.toString();
    }

}

/*
 * $Log: TwSharebillBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

