package jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp;


/**
 * <p>[概 要] 診断情報取得要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/19 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2007/01/19 野崎 啓史 v2_2-22 変更
 */
public final class CheckInfoGetReqMsgBO extends
                AbstractCheckInfoDispRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoGetReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ユーザ区分名称です。
     */
    private String userkbnNm;

    //v2_2-22 変更開始
    ///**
    // * 監視装置IDです。
    // */
    //private String sotiId;

    ///**
    // * 子監視装置IDです。
    // */
    //private String koSotiId;

    ///**
    // * 診断グループ識別です。
    // */
    //private String shindanG;

    /**
     * 操作履歴登録用情報です。
     */
    private EventHistoryInfoBO eventHistoryInfoBo = null;
    //v2_2-22 変更終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public CheckInfoGetReqMsgBO() {

    }


    /**
     * <p>[概 要] ユーザ区分名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分名称
     */
    public String getUserkbnNm() {

        return userkbnNm;
    }


    /**
     * <p>[概 要] ユーザ区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserkbnNm ユーザ区分名称
     */
    public void setUserkbnNm(String newUserkbnNm) {

        userkbnNm = newUserkbnNm;
    }


    //v2_2-22 削除開始
    ///**
    // * <p>[概 要] 監視装置IDを取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 監視装置ID
    // */
    //public String getSotiId() {

    //    return sotiId;
    //}


    ///**
    // * <p>[概 要] 監視装置IDを設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newSotiId 監視装置ID
    // */
    //public void setSotiId(String newSotiId) {

    //    sotiId = newSotiId;
    //}


    ///**
    // * <p>[概 要] 子監視装置IDを取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 子監視装置ID
    // */
    //public String getKoSotiId() {

    //    return koSotiId;
    //}


    ///**
    // * <p>[概 要] 子監視装置IDを設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKoSotiId 子監視装置ID
    // */
    //public void setKoSotiId(String newKoSotiId) {

    //    koSotiId = newKoSotiId;
    //}


    ///**
    // * <p>[概 要] 診断グループ識別を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return 診断グループ識別
    // */
    //public String getShindanG() {

    //    return shindanG;
    //}


    ///**
    // * <p>[概 要] 診断グループ識別を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newShindanG 診断グループ識別
    // */
    //public void setShindanG(String newShindanG) {

    //    shindanG = newShindanG;
    //}
    //v2_2-22 削除終了

    /**
     * <p>[概 要] 操作履歴登録用情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @return 操作履歴登録用情報
     */
    public EventHistoryInfoBO getEventHistoryInfoBo() {
        return eventHistoryInfoBo;
    }


    /**
     * <p>[概 要] 操作履歴登録用情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @param newEventHistoryInfoBo 操作履歴登録用情報
     */
    public void setEventHistoryInfoBo(EventHistoryInfoBO newEventHistoryInfoBo) {
        eventHistoryInfoBo = newEventHistoryInfoBo;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", userkbnNm = ");
        sb.append(userkbnNm);
        //v2_2-22 変更開始
        //sb.append(", sotiId = ");
        //sb.append(sotiId);
        //sb.append(", koSotiId = ");
        //sb.append(koSotiId);
        //sb.append(", shindanG = ");
        //sb.append(shindanG);
        sb.append(", eventHistoryInfoBo = {");
        sb.append(eventHistoryInfoBo);
        sb.append("}");
        //v2_2-22 変更終了
        return sb.toString();
    }


    /**
     * <p>[概 要] 診断情報取得応答電文のインスタンスを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報取得応答電文
     */
    public AbstractCheckInfoDispResponseMsgBO getResponseMessage() {

        return new CheckInfoGetRsltMsgBO(this);
    }
}

/*
 * $Log: CheckInfoGetReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */