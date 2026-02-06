package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;

/**
 * <p>[概 要] ＷＫデータ作成のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwDataSakuseiBO extends AbstractDataSakuseiBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwDataSakuseiBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * CSVデータです。
     */
    private String[] csvRowData;

    /**
     * <p>[概 要] ＷＫデータ作成です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataSakuseiBo データ作成要求管理テーブル格納クラス
     */
    public TwDataSakuseiBO(DataSakuseiBO dataSakuseiBo) {
        super(dataSakuseiBo);
    }

    /**
     * <p>[概 要] CSVデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newcsvRowData CSVデータ
     */
    public void setCsvRowData(String[] newcsvRowData) {
        this.csvRowData = newcsvRowData;
    }

    /**
     * <p>[概 要] CSVデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return csvRowData CSVデータ
     */
    public String[] getCsvRowData() {
        return csvRowData;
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
        sb.append(", csvRowData = {");
        for (int i = 0; i < csvRowData.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append(csvRowData[i]);
        }
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: TwDataSakuseiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

