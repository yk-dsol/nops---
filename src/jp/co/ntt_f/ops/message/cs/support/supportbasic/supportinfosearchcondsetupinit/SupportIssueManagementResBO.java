package jp.co.ntt_f.ops.message.cs.support.supportbasic.supportinfosearchcondsetupinit;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 対応情報検索条件設定メニューレスポンスメッセージオブジェクトです。</p>
 * <p>[詳 細] クライアントサーバーのパラメータ受け渡しを実装する場合に使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/24 変更。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/07 内海 淳 初版
 * @author 2007/01/24 田中 正晃 v2_2-23 変更
 */
public class SupportIssueManagementResBO extends AbstractSupportRequestMsgBO  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportIssueManagementResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応基本有無(対応基本無し)です。
     */
    public static final int TAIOU_UMU_NO_DATA = 0;

    /**
     * 対応基本有無(対応基本有り)です。
     */
    public static final int TAIOU_UMU_FIND = 1;

    // v2_2-23 追加開始
    /**
     * 対応基本有無(対応基本有り)です。
     */
    public static final int TAIOU_UMU_FIND_2 = 2;
    // v2_2-23 追加終了

    /**
     * 対応基本有無(検索エラー)です。
     */
    public static final int TAIOU_UMU_ERROR = 9;

    /**
     * 更新結果(ＤＢ更新正常)です。
     */
    public static final int UPD_RESULT_NORMAL = 0;

    /**
     * 更新結果(ＤＢ更新エラー)です。
     */
    public static final int UPD_RESULT_ERROR = 9;

    /**
     * 対応基本有無です。
     */
    private int taiouUmu = NullValueConstants.INT_NULL;

    /**
     * 更新結果です。
     */
    private int updResult = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportIssueManagementResBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SupportIssueManagementResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 対応基本有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本有無
     */
    public int getTaiouUmu() {
        return taiouUmu;
    }

    /**
     * <p>[概 要] 対応基本有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouUmu 対応基本有無
     */
    public void setTaiouUmu(int newTaiouUmu) {
        taiouUmu = newTaiouUmu;
    }

    /**
     * <p>[概 要] 更新結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新結果
     */
    public int getUpdResult() {
        return updResult;
    }

    /**
     * <p>[概 要] 更新結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdResult 更新結果
     */
    public void setUpdResult(int newUpdResult) {
        updResult = newUpdResult;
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
        sb.append(", taiouUmu = ");
        sb.append(taiouUmu);
        sb.append(", updResult = ");
        sb.append(updResult);

        return sb.toString();
    }

}

/*
 * $Log: SupportIssueManagementResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
