package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] マスク状態ワークエリアを表現します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class MaskStatWorkAreaBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MaskStatWorkAreaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報マスク状態のリストです。
     */
    private ArrayList keihouMskPosList = new ArrayList();

    /**
     * 停電マスク状態のリストです。
     */
    private ArrayList tidenMskPosList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MaskStatWorkAreaBO() {
    }


    /**
     * <p>[概 要] 警報マスク状態リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報マスク状態リスト
     */
    public ArrayList getKeihouMskPosList() {
        return keihouMskPosList;
    }

    /**
     * <p>[概 要] 警報マスク状態リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouMskStat 警報マスク状態リスト
     */
    public void setKeihouMskPosList(ArrayList newKeihouMskStat) {
        keihouMskPosList = newKeihouMskStat;
    }

    /**
     * <p>[概 要] 停電マスク状態リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク状態リスト
     */
    public ArrayList getTidenMskPosList() {
        return tidenMskPosList;
    }

    /**
     * <p>[概 要] 停電マスク状態リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenMskPosList 停電マスク状態のリスト
     */
    public void setTidenMskPosList(ArrayList newTidenMskPosList) {
        tidenMskPosList = newTidenMskPosList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("MaskStatWorkAreaBO = {");
        if (keihouMskPosList.size() == 0) {
            sb.append("keihouMskPosList = null, ");
        }
        for (int i = 0; i < keihouMskPosList.size(); i++) {
            sb.append("keihouMskPosList[" + i + "]");
            sb.append(keihouMskPosList.get(i));
            if (!(i == keihouMskPosList.size() - 1)) {
                sb.append(", ");
            }
        }
        if (tidenMskPosList.size() == 0) {
            sb.append("tidenMskPosList = null");
        }
        for (int j = 0; j < tidenMskPosList.size(); j++) {
            sb.append("tidenMskPosList[" + j + "]");
            sb.append(tidenMskPosList.get(j));
            if (!(j == tidenMskPosList.size() - 1)) {
                sb.append(", ");
            }
        }
        sb.append("}");

        return new String(sb);
    }

}

/*
 * $Log: MaskStatWorkAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
