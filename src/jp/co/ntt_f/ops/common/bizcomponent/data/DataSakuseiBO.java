package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.util.Date;
//v2_2-28追加行
import java.sql.Timestamp;


/**
 * <p>[概 要] データ作成要求管理テーブル格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/XX/XX 初版
 *            2006/12/27 v2_2-28変更</p>
 * <p>Copyright(c) 2005,2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2005/XX/XX 坂田 一弘 初版
 * @author 2006/12/27 増子 涼介 v2_2-28変更
 */
public class DataSakuseiBO extends AbstractDataSakuseiBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから受信電文を取得するKEYです。
     */
    public static final String DATASAKUSEI_MESSAGE_KEY = "DATASAKUSEI_MESSAGE_KEY";

    /**
     * レコード更新日時です。
     */
    private Date recTimestamp;

    //v2_2-28変更開始
    /**
     * データ作成要求日時です。
     */
    private Timestamp dataSaDt;
    //v2_2-28変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataSakuseiBO() {
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbo コピーの元になるBO
     */
    public DataSakuseiBO(DataSakuseiBO newDbo) {
        super(newDbo);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     * @param newDataSakuseiId データ作成ID
     */
    public DataSakuseiBO(String newUserId, long newDataSakuseiId) {
        super(newUserId, newDataSakuseiId);
        // ダミー
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Date getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Date newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    //v2_2-28追加開始
    /**
     * <p>[概 要] データ作成要求日時をを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaDt を戻します。
     */
    public Timestamp getDataSaDt() {
        return dataSaDt;
    }
    /**
     * <p>[概 要] データ作成要求日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaDt dataSaDt を設定。
     */
    public void setDataSaDt(Timestamp newDataSaDt) {
        dataSaDt = newDataSaDt;
    }
    //v2_2-28追加終了
}

/*
 * $Log: DataSakuseiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
