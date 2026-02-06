package jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp;


import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 停電情報表示結果電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 機能名称が「停電」→「受電形態」に変更されています。(v2_2-05)。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/xx/xx 初版。
 *            2007/01/26 v2_2-05 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @author 2007/01/26 鄭林琳 v2_2-05 変更
 */
public class PowerfailInfoDispRsltMsgBO extends AbstractCsMessage {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailInfoDispRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル情報です。
     */
    private PowerfailInfoDispBO bilInfoBO = null;

    /**
     * 停電情報です。
     */
    //v2_2-05 削除行
    //private List powerfailInfoBOList = null;

    /**
     * 共有ビル情報です。
     */
    private List commonBilInfoList = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailInfoDispRsltMsgBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public PowerfailInfoDispRsltMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[機 能] 共有ビル情報を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有ビル情報
     */
    public List getCommonBilInfoList() {
        return commonBilInfoList;
    }

    /**
     * <p>[機 能] 共有ビル情報を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommonBilInfoList 共有ビル情報
     */
    public void setCommonBilInfoList(List newCommonBilInfoList) {
        this.commonBilInfoList = newCommonBilInfoList;
    }

    /**
     * <p>[機 能] ビル情報を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    public PowerfailInfoDispBO getBilInfoBO() {
        return bilInfoBO;
    }

    /**
     * <p>[機 能] ビル情報を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilInfoBO ビル情報
     */
    public void setBilInfoBO(PowerfailInfoDispBO newBilInfoBO) {
        this.bilInfoBO = newBilInfoBO;
    }

    /**
     * <p>[機 能] 停電情報を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 削除</p>
     * @return 停電情報
     */
    //public List getPowerfailInfoBOList() {
    //    return powerfailInfoBOList;
    //}

    /**
     * <p>[機 能] 停電情報を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 削除</p>
     * @param newPowerfailInfoBOList 停電情報
     */
    //public void setPowerfailInfoBOList(List newPowerfailInfoBOList) {
    //    this.powerfailInfoBOList = newPowerfailInfoBOList;
    //}

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", bilInfoBO = {");
        sb.append(bilInfoBO);
        sb.append("}");
        // v2_2-05 削除開始
        //sb.append(", powerfailInfoBOList = {");
        //if (powerfailInfoBOList != null) {
        //
        //    int size = powerfailInfoBOList.size();
        //    for (int i = 0; i < size; i++) {
        //        if (0 < i) {
        //            sb.append(", ");
        //        }
        //        sb.append("[");
        //        sb.append(i);
        //        sb.append("] = ");
        //        sb.append("{");
        //        sb.append(powerfailInfoBOList.get(i)).toString();
        //        sb.append("}");
        //    }
        //}
        //sb.append("}");
        // v2_2-05 削除終了
        sb.append(", commonBilInfoList = {");
        if (commonBilInfoList != null) {

            int size = commonBilInfoList.size();
            for (int i = 0; i < size; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(commonBilInfoList.get(i)).toString();
                sb.append("}");
            }
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 *$Log: PowerfailInfoDispRsltMsgBO.java,v $
 *Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */