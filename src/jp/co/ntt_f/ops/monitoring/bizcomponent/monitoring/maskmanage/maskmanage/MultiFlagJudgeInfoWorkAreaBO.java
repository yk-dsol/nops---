package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.util.ArrayList;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 複合フラグ判定情報ワークエリアを表現します。</p>
 * <p>[詳 細] マスク管理機能内で設定され、判定後、発生中Ｅ、警報履歴Ｅに
 *            反映されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class MultiFlagJudgeInfoWorkAreaBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MultiFlagJudgeInfoWorkAreaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 複合フラグ判定情報のリストです。
     */
    private ArrayList multiFlgJudgeInfoList = new ArrayList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MultiFlagJudgeInfoWorkAreaBO() {
    }


    /**
     * <p>[概 要] 複合フラグ判定情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 複合フラグ判定情報リスト
     */
    public ArrayList getMultiFlgJudgeInfoList() {
        return multiFlgJudgeInfoList;
    }

    /**
     * <p>[概 要] 複合フラグ判定情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMultiFlgJudgeInfoList 複合フラグ判定情報リスト
     */
    public void setMultiFlgJudgeInfoList(
            ArrayList newMultiFlgJudgeInfoList) {
        multiFlgJudgeInfoList = newMultiFlgJudgeInfoList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("MultiFlagJudgeInfoWorkAreaBO = {");
        if (multiFlgJudgeInfoList.size() == 0) {
            sb.append("multiFlgJudgeInfoList = null");
        }
        for (int i = 0; i < multiFlgJudgeInfoList.size(); i++) {
            sb.append("multiFlgJudgeInfoList[" + i + "]");
            sb.append(multiFlgJudgeInfoList.get(i));
            if (!(i == multiFlgJudgeInfoList.size() - 1)) {
                sb.append(", ");
            }
        }
        sb.append("}");

        return new String(sb);
    }

}

/*
 * $Log: MultiFlagJudgeInfoWorkAreaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
