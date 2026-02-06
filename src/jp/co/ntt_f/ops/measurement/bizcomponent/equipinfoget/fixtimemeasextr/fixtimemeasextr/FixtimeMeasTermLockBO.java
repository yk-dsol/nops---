package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測端子排他取得情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/6 CWK2-0295SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

final class FixtimeMeasTermLockBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasTermLockBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 定時計測要求IDです。
     */
    private long teijiYoukyuId = NullValueConstants.LONG_NULL;

    /**
     * 監視装置IDのリストです。
     */
    private List sotiIdList;

    /**
     * <p>[概 要] 定時計測要求IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測要求ID
     */
    public long getTeijiYoukyuId() {
        return teijiYoukyuId;
    }

    /**
     * <p>[概 要] 定時計測要求IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiYoukyuId 定時計測要求ID
     */
    public void setTeijiYoukyuId(long newTeijiYoukyuId) {
        teijiYoukyuId = newTeijiYoukyuId;
    }

    /**
     * <p>[概 要] 監視装置IDリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置IDリスト
     */
    public List getSotiIdList() {
        return sotiIdList;
    }

    /**
     * <p>[概 要] 監視装置IDリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdArr 監視装置IDリスト
     */
    public void setSotiIdList(List newSotiIdArr) {
        sotiIdList = newSotiIdArr;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("teijiYoukyuId = ");
        sb.append(teijiYoukyuId);
        sb.append("sotiIdList = {");
        for (int i = 0; sotiIdList.size() > i; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(sotiIdList.get(i));
        }
        sb.append("}");
        return sb.toString();
    }
}
/*
 * $Log: FixtimeMeasTermLockBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
