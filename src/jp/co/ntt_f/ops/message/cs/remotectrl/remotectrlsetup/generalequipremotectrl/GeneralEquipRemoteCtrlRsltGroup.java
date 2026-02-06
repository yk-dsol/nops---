package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

//CWK2-0087MA 追加行
import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 一般設備遠隔制御結果情報クラスです。</p>
 * <p>[詳 細] 一般設備遠隔制御結果情報の繰り返し部です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/05/26 CWK2-0151 SP 対応。
 *            2006/08/19 CWK2-0087 MA 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 * @author 2006/08/19 瀧宮 善正 CWK2-0087 MA 故障対応
 */
public class GeneralEquipRemoteCtrlRsltGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlRsltGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 一般設備制御結果です。
     */
    private String ctrlRslt;

    /**
     * 一般設備制御エラー内容です。
     */
    private String ctrlErrorNaiyo;

    //CWK2-0087MA 追加開始
    /**
     * 時計情報です。
     */
    private Timestamp time;
    //CWK2-0087MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlRsltGroup() {

        super();
    }


    /**
     * <p>[概 要] 一般設備制御結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一般設備制御結果
     */
    public String getCtrlRslt() {

        return ctrlRslt;
    }


    /**
     * <p>[概 要] 一般設備制御結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlRslt 一般設備制御結果
     */
    public void setCtrlRslt(String newCtrlRslt) {

        ctrlRslt = newCtrlRslt;
    }


    /**
     * <p>[概 要] 一般設備制御エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一般設備制御エラー内容
     */
    public String getCtrlErrorNaiyo() {

        return ctrlErrorNaiyo;
    }


    /**
     * <p>[概 要] 一般設備制御エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCtrlErrorNaiyo 一般設備制御エラー内容
     */
    public void setCtrlErrorNaiyo(String newCtrlErrorNaiyo) {

        ctrlErrorNaiyo = newCtrlErrorNaiyo;
    }

    //CWK2-0087MA 追加開始
    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public Timestamp getTime() {

        return time;
    }


    /**
     * <p>[概 要] 時計情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTime 時計情報
     */
    public void setTime(Timestamp newTime) {

        time = newTime;
    }
    //CWK2-0087MA 追加終了


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 配列添字
     * @return 文字列
     */
    public String toString(int index) {

        StringBuffer sb = new StringBuffer();

        sb.append("ctrlRslt[" + index + "] = ");
        sb.append(ctrlRslt);
        sb.append(", ctrlErrorNaiyo[" + index + "] = ");
        sb.append(ctrlErrorNaiyo);
        //CWK2-0087MA 追加開始
        sb.append(",time[" + index + "] = ");
        sb.append(time);
        //CWK2-0087MA 追加終了

        return sb.toString();

    }
}

/*
 * $Log: GeneralEquipRemoteCtrlRsltGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
