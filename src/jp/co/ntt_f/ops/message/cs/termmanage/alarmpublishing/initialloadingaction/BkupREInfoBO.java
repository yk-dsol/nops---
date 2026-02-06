package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction;

import jp.co.ntt_f.ops.message.cs.common.AbstractBilInfoBO;

/**
 * <p>[概 要] 簡易RE情報クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @see AbstractBilInfoBO
 */
public final class BkupREInfoBO extends AbstractBilInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupREInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 簡易RE有無です。
     */
    private boolean bkupREFlag = false;

    /**
     * <p>[概 要] 簡易RE有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有有無
     */
    public boolean getBkupREFlag() {
        return bkupREFlag;
    }

    /**
     * <p>[概 要] 簡易RE有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBkupREFlag 簡易RE有無
     */
    public void setBkupREFlag(boolean newBkupREFlag) {
        bkupREFlag = newBkupREFlag;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("bkupREFlag = ");
        sb.append(bkupREFlag);
        sb.append(super.getDetailListToString());

        return sb.toString();

    }

}

/*
 * $Log: BkupREInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */