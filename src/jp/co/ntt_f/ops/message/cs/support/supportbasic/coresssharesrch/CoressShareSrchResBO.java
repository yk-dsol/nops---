package jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 対応先一覧情報検索用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.3.1, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/01 CWK2-0297 SI4 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/01 森 美也子 CWK2-0297 SI4
 */
public class CoressShareSrchResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CoressShareSrchResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * 対応先情報です。
     */
    private CoressShareSrchResDataBO[] coressShareSrchResDataBO = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CoressShareSrchResBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 電文共通項目のみコピーします。
     *            また、発生時刻を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public CoressShareSrchResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 対応先情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先情報
     */
    public CoressShareSrchResDataBO[] getCoressShareSrchResDataBO() {
        return coressShareSrchResDataBO;
    }
    /**
     * <p>[概 要] 対応先情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCoressShareSrchResDataBO 対応先情報
     */
    public void setCoressShareSrchResDataBO(
            CoressShareSrchResDataBO[] newCoressShareSrchResDataBO) {
        coressShareSrchResDataBO = newCoressShareSrchResDataBO;
    }
}

/*
 * $Log: CoressShareSrchResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
