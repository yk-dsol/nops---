package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

/**
 * <p>[概 要] 画面初期情報取得（他画面起動）要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/23 CWK2-0126PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/3/23 伊藤正顕 CWK2-0126PT 故障改修
 */
public class ScrInitInfoGetOtherReqMsgBO extends RegIntMeasRedispReqMsgBO
    implements IScrInitInfoGetBO , ISystemNumGetBO{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitInfoGetOtherReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    //CWK2-0126PT 追加開始
    /**
     * システム番号取得処理フラグです。
     */
    private boolean systemNumGetFlg = false;
    //CWK2-0126PT 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ScrInitInfoGetOtherReqMsgBO() {

    }

    /**
     * <p>[概 要] システム番号取得処理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @return システム番号取得処理フラグ
     */
    public boolean getSystemNumGetFlg() {

        return systemNumGetFlg;

    }

    /**
     * <p>[概 要] システム番号取得処理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0126PT対応により追加。</p>
     * @param newSystemNumGetFlg システム番号取得処理フラグ
     */
    public void setSystemNumGetFlg(boolean newSystemNumGetFlg) {

        systemNumGetFlg = newSystemNumGetFlg;

    }

    /**
     * <p>[概 要] 画面初期情報取得（他画面起動）結果電文を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面初期情報取得（他画面起動）結果電文
     */
    public AbstractRegIntMeasDispReplyMsgBO getResponseMessage() {

        return new ScrInitInfoGetOtherReplyMsgBO(this);
    }
}

/*
 * $Log: ScrInitInfoGetOtherReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */