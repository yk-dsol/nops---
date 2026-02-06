package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;

/**
 * <p>[概 要] 装置情報のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwSotiHBO extends AbstractDataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwSotiHBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     *  レコードIDです。
     */
    private String recId;

    /**
     *  資産管理会社コードです。
     */
    private String sisnkaiCd;

    /**
     *  資産管理事業本部コードです。
     */
    private String sisnjghbCd;

    /**
     *  資産管理事業部コードです。
     */
    private String sisnjgbuCd;

    /**
     *  資産管理事業所コードです。
     */
    private String sisnjgshCd;

    /**
     *  監視設備IDです。
     */
    private String kansiId;

    /**
     * <p>[概 要] 装置情報です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成要求管理テーブル格納クラス
     */
    public TwSotiHBO(DataSakuseiBO dataSakuseiBo) {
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
     * <p>[概 要] 資産管理会社コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社コード
     */
    public void setSisnkaiCd(String newSisnkaiCd) {
        this.sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理会社コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コード
     */
    public String getSisnkaiCd() {
        return this.sisnkaiCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部コード
     */
    public void setSisnjghbCd(String newSisnjghbCd) {
        this.sisnjghbCd = newSisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部コード
     */
    public String getSisnjghbCd() {
        return this.sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部コード
     */
    public void setSisnjgbuCd(String newSisnjgbuCd) {
        this.sisnjgbuCd = newSisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業部コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部コード
     */
    public String getSisnjgbuCd() {
        return this.sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所コード
     */
    public void setSisnjgshCd(String newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所コード
     */
    public String getSisnjgshCd() {
        return this.sisnjgshCd;
    }

    /**
     * <p>[概 要] 監視設備IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiId 監視設備ID
     */
    public void setKansiId(String newKansiId) {
        this.kansiId = newKansiId;
    }

    /**
     * <p>[概 要] 監視設備IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視設備ID
     */
    public String getKansiId() {
        return this.kansiId;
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
        sb.append(", sisnkaiCd = ");
        sb.append(sisnkaiCd);
        sb.append(", sisnjghbCd = ");
        sb.append(sisnjghbCd);
        sb.append(", sisnjgbuCd = ");
        sb.append(sisnjgbuCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", kansiId = ");
        sb.append(kansiId);

        return sb.toString();
    }
}

/*
 * $Log: TwSotiHBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

