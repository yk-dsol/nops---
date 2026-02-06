package jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction;

import jp.co.ntt_f.ops.message.cs.common.AbstractBilInfoBO;

/**
 * <p>[概 要] エンジン情報ヘッダの格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractBilInfoBO
 */
public final class EngInfoHeadBO extends AbstractBilInfoBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngInfoHeadBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 共有有無です。
     */
    private boolean shareFlag = false;

    /**
     * エンジン有無です。
     */
    private boolean engineFlag = false;

    /**
     * <p>[概 要] 共有有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有有無
     */
    public boolean getShareFlag() {
        return shareFlag;
    }

    /**
     * <p>[概 要] 共有有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShareFlag 共有有無
     */
    public void setShareFlag(boolean newShareFlag) {
        shareFlag = newShareFlag;
    }

    /**
     * <p>[概 要] エンジン有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無
     */
    public boolean getEngineFlag() {
        return engineFlag;
    }

    /**
     * <p>[概 要] エンジン有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineFlag エンジン有無
     */
    public void setEngineFlag(boolean newEngineFlag) {
        engineFlag = newEngineFlag;
    }

    /**
     * <p>[概 要] このオブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("shareFlag = ");
        sb.append(shareFlag);
        sb.append(", engineFlag = ");
        sb.append(engineFlag);
        sb.append(", ");
        sb.append(super.getDetailListToString());

        return new String(sb);

    }

}

/*
 * $Log: EngInfoHeadBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */