package jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 診断情報表示要求電文の抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/19 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2007/01/19 野崎 啓史 v2_2-22 変更
 */
public abstract class AbstractCheckInfoDispRequestMsgBO extends
                AbstractCsMessage implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractCheckInfoDispRequestMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 振分情報(画面初期表示)です。
     * 前診断情報制御処理
     */
    public static final String DESISION_TYPE_P_1 = "画面初期表示";

    /**
     * 振分情報(前診断)です。
     * 前診断情報制御処理
     */
    public static final String DESISION_TYPE_P_2 = "前診断";

    /**
     * 振分情報(次診断)です。
     */
    public static final String DESISION_TYPE_P_3 = "次診断";

    /**
     * 診断情報表示電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BC0601";

    /**
     * 振分情報です。
     */
    private String desisionType;

    //v2_2-22 追加開始
    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 子監視装置IDです。
     */
    private String koSotiId;

    /**
     * 診断グループ識別です。
     */
    private String shindanG;

    /**
     * 診断情報単位です。
     */
    private String checkInfoUnit = null;
    //v2_2-22 追加終了


    /**
     * <p>[概 要] 振分情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DP1の分岐タイプ
     */
    public String getDesisionType() {

        return desisionType;
    }


    /**
     * <p>[概 要] 振分情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionType DP1の分岐タイプ
     */
    public void setDesisionType(String newDesisionType) {

        this.desisionType = newDesisionType;
    }


    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @return 監視装置ID
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {

        sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 子監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @return 子監視装置ID
     */
    public String getKoSotiId() {

        return koSotiId;
    }


    /**
     * <p>[概 要] 子監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @param newKoSotiId 子監視装置ID
     */
    public void setKoSotiId(String newKoSotiId) {

        koSotiId = newKoSotiId;
    }


    /**
     * <p>[概 要] 診断グループ識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @param newShindanG 診断グループ識別
     */
    public void setShindanG(String newShindanG) {

        shindanG = newShindanG;
    }


    /**
     * <p>[概 要] 診断グループ識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @return 診断グループ識別
     */
    public String getShindanG() {

        return shindanG;
    }


    /**
     * <p>[概 要] 診断情報単位を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @return 診断情報単位
     */
    public String getCheckInfoUnit() {
        return checkInfoUnit;
    }


    /**
     * <p>[概 要] 診断情報単位を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/19 v2_2-22 追加</p>
     * @param newCheckInfoUnit 診断情報単位
     */
    public void setCheckInfoUnit(String newCheckInfoUnit) {
        this.checkInfoUnit = newCheckInfoUnit;
    }


    /**
     * <p>[概 要] 応答電文のインスタンスを作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 応答電文
     */
    public abstract AbstractCheckInfoDispResponseMsgBO getResponseMessage();


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        // デシジョンタイプ
        sb.append(", desisionType = ");
        sb.append(desisionType);
        //v2_2-22 追加開始
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", koSotiId = ");
        sb.append(koSotiId);
        sb.append(", shindanG = ");
        sb.append(shindanG);
        sb.append(", checkInfoUnit = ");
        sb.append(checkInfoUnit);
        //v2_2-22 追加終了
        return sb.toString();
    }
}

/*
 * $Log: AbstractCheckInfoDispRequestMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */