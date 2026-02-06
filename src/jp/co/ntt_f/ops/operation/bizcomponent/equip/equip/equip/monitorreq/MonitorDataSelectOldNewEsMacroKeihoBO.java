package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マクロ警報テーブル旧新データ格納電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class MonitorDataSelectOldNewEsMacroKeihoBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataSelectOldNewEsMacroKeihoBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 旧テーブルデータリストです。
     */
    private EsMacroKeihoBO oldDataList;

    /**
     * 新テーブルデータリストです。
     */
    private EsMacroKeihoBO newDataList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorDataSelectOldNewEsMacroKeihoBO() {
    }

    /**
     * <p>[概 要] 旧テーブルデータリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaId
     */
    public EsMacroKeihoBO getOldDataList() {
        return oldDataList;
    }

    /**
     * <p>[概 要] 旧テーブルデータリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOldDataList データ作成要求ＩＤ
     */
    public void setOldDataList(EsMacroKeihoBO newOldDataList) {
        this.oldDataList = newOldDataList;
    }

    /**
     * <p>[概 要] 新テーブルデータリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaId
     */
    public EsMacroKeihoBO getNewDataList() {
        return newDataList;
    }

    /**
     * <p>[概 要] 新テーブルデータリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNewDataList データ作成要求ＩＤ
     */
    public void setNewDataList(EsMacroKeihoBO newNewDataList) {
        this.newDataList = newNewDataList;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(oldDataList.toString());
        sb.append(newDataList.toString());
        return sb.toString();
    }

}

/*
 * $Log: MonitorDataSelectOldNewEsMacroKeihoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
