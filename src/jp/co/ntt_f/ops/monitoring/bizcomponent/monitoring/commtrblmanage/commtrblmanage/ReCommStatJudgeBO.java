package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＲＥ通信状態判定情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class ReCommStatJudgeBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReCommStatJudgeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReCommStatJudgeBO() {
        super();
    }

    /**
     * ＲＥ通信状態判定CD。
     */
    private int reTushinCd;

    /**
     * 情報転送装置ID。
     */
    private String xferId;

    /**
     * 警報ID。
     */
    private long keihoId;

    /**
     * マスク終了日時。
     */
    private Timestamp mskEndDt;

    /**
     * <p>[概 要] マスク終了日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マスク終了日時
     */
    public Timestamp getMskEndDt() {
        return mskEndDt;
    }

    /**
     * <p>[概 要] マスク終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMskEndDt マスク終了日時
     */
    public void setMskEndDt(Timestamp newMskEndDt) {
        this.mskEndDt = newMskEndDt;
    }

    /**
     * <p>[概 要] 警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        this.keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置ID
     */
    public String getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ID
     */
    public void setXferId(String newXferId) {
        this.xferId = newXferId;
    }

    /**
     * <p>[概 要] ＲＥ通信状態判定CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ通信状態判定CD
     */
    public int getReTushinCd() {
        return reTushinCd;
    }

    /**
     * <p>[概 要] ＲＥ通信状態判定CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReTushinCd ＲＥ通信状態判定CD
     */
    public void setReTushinCd(int newReTushinCd) {
        this.reTushinCd = newReTushinCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        // 共通項目系ダンプ
        sb.append("reTushinCd = ");
        sb.append(reTushinCd);
        sb.append("xferId = ");
        sb.append(xferId);
        sb.append("mskEndDt = ");
        sb.append(mskEndDt);

        return sb.toString();
    }
}

/*
 * $Log: ReCommStatJudgeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
