package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.losttestinfoget;

import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 劣化運転状態情報要求送信情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class LostOpeStatInfoReqSendBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LostOpeStatInfoReqSendBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "LOSTOPESTATINFOREQSENDBO_PARAM_KEY";

    /**
     * 運転状態グループID格納リストです。
     */
    private List untngIdList;

    /**
     * 監視装置ID格納リストです。
     */
    private List sotiIdList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public LostOpeStatInfoReqSendBO() {
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public LostOpeStatInfoReqSendBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 監視装置ID格納リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID格納リスト
     */
    public List getSotiIdList() {
        return sotiIdList;
    }

    /**
     * <p>[概 要] 運転状態グループID格納リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループID格納リスト
     */
    public List getUntngIdList() {
        return untngIdList;
    }

    /**
     * <p>[概 要] 監視装置ID格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdList 監視装置ID格納リスト
     */
    public void setSotiIdList(List newSotiIdList) {
        sotiIdList = newSotiIdList;
    }

    /**
     * <p>[概 要] 運転状態グループID格納リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngIdList 運転状態グループID格納リスト
     */
    public void setUntngIdList(List newUntngIdList) {
        untngIdList = newUntngIdList;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", untngIdList = ");
        sb.append(untngIdList);
        sb.append(", sotiIdList = ");
        sb.append(sotiIdList);
        return sb.toString();
    }
}
/*
 * $Log: LostOpeStatInfoReqSendBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */