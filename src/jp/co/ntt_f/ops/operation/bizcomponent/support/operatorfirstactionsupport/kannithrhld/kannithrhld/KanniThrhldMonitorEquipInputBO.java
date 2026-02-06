package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhld.kannithrhld;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 簡易しきい値監視設備更新入力情報データビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/08 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/08 米谷 幸城 初版
 */
final class KanniThrhldMonitorEquipInputBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldMonitorEquipInputBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 簡易しきい値管理ＩＤです。
     */
    private long kanniShikiiId = NullValueConstants.LONG_NULL;

    /**
     * 簡易しきい値ステータスコードです。
     */
    private int kanninStsCd = NullValueConstants.INT_NULL;

    /**
     * レコード更新者です。
     */
    private String recUpdateId = null;

    /**
     * <p>[概 要] 簡易しきい値ステータスコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値ステータスコード
     */
    public int getKanninStsCd() {
        return kanninStsCd;
    }

    /**
     * <p>[概 要] 簡易しきい値ステータスコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanninStsCd 簡易しきい値ステータスコード
     */
    public void setKanninStsCd(int newKanninStsCd) {
        this.kanninStsCd = newKanninStsCd;
    }

    /**
     * <p>[概 要] 簡易しきい値管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易しきい値管理ＩＤ
     */
    public long getKanniShikiiId() {
        return kanniShikiiId;
    }

    /**
     * <p>[概 要] 簡易しきい値管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniShikiiId 簡易しきい値管理ＩＤ
     */
    public void setKanniShikiiId(long newKanniShikiiId) {
        this.kanniShikiiId = newKanniShikiiId;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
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
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append("kanniShikiiId = [");
        sb.append(kanniShikiiId);
        sb.append("],");
        sb.append("kanninStsCd = [");
        sb.append(kanninStsCd);
        sb.append("],");
        sb.append("recUpdateId = [");
        sb.append(recUpdateId);
        sb.append("]");
        return sb.toString();
    }
}

/*
 * $Log: KanniThrhldMonitorEquipInputBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
