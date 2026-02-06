package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;

/**
 * <p>[概 要] 通常監視依頼処理指示クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 */
class NormalMonitoringAcceptBO extends DataSakuseiBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NormalMonitoringAcceptBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから受信電文を取得するKEYです。
     */
    public static final String PARAM_KEY = "NORMALMONITORINGACCEPT_MESSAGE_KEY";

    /**
     * 監視装置ＩＤリストです。
     */
    private DataReflectRequestGroupList kansiSoti;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbo コピーの元になるBO
     */
    public NormalMonitoringAcceptBO(DataSakuseiBO newDbo) {
        super(newDbo);
    }

    /**
     * <p>[概 要] 監視装置ＩＤを取得します。</p>
     * <p>[詳 細] 1～3を指定（各検索処理毎のIN句を指定）します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public DataReflectRequestGroupList getKansiSoti() {
        return this.kansiSoti;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiSoti 監視装置ＩＤ
     */
    public void setKansiSoti(DataReflectRequestGroupList newKansiSoti) {
        this.kansiSoti = newKansiSoti;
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
        sb.append(", kansiSoti = ").append(this.kansiSoti);
        return sb.toString();
    }

}

/*
 * $Log: NormalMonitoringAcceptBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
