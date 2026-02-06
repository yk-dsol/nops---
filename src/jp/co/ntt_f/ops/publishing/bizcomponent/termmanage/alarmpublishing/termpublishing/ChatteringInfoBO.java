package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 多発警報設定情報の格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/7/3 CWK2-0257PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/7/3 戸谷 孝太郎 初版
 * @see IBusinessObject
 */
public final class ChatteringInfoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChatteringInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 発生警報IDです。
     */
    private long genId = NullValueConstants.LONG_NULL;

    /**
     * 設定日時です。
     */
    private Timestamp chattSetMdt;

    /**
     * <p>[概 要] 発生警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    public long getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     */
    public void setGenId(long newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] 設定日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定日時
     */
    public Timestamp getChattSetMdt() {
        return chattSetMdt;
    }

    /**
     * <p>[概 要] 設定日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChattSetMdt 設定日時
     */
    public void setChattSetMdt(Timestamp newChattSetMdt) {
        chattSetMdt = newChattSetMdt;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("genId = ");
        sb.append(genId);
        sb.append(", chattSetMdt = ");
        sb.append(chattSetMdt);

        return new String(sb);
    }
}

/*
 * $Log: ChatteringInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */