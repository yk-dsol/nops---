package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common;

import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 検索結果のキー値と項目のリストを格納します。</p>
 * <p>[詳 細] 地気端子／計測端子の有無チェックで使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2012/04/02 II-V1-5-3 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/04/02 京谷 和浩 初版
 */
final class TermNoCheckBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermNoCheckBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = "";

    /**
     * 警報リストです。
     */
    private List keihoList = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TermNoCheckBO() {
        super();
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 警報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報リスト
     */
    public List getKeihoList() {
        return keihoList;
    }

    /**
     * <p>[概 要] 警報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoList 警報リスト
     */
    public void setKeihoList(List newKeihoList) {
        this.keihoList = newKeihoList;
    }

    /**
     * <p>[概 要] 保持情報の文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("sotiId = ");
        sb.append(sotiId);
        for (int i = 0; i < keihoList.size(); i++) {
            sb.append("keihoList[" + i + "]");
            sb.append(keihoList.get(i));
        }
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: TermNoCheckBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
